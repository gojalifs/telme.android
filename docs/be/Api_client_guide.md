# Panduan Client REST API — Telme Downloader

Dokumen ini menjelaskan alur integrasi client (web, mobile, atau backend) ke REST API Telme Downloader. Spesifikasi mesin tersedia di:

## 1. Ringkasan

API memakai model asinkron:

```
Client                         API                      Redis        Worker
  |  POST /v1/inspect           |                         |             |
  |---------------------------> | inspect metadata        |             |
  | <-------------------------- | inspection_id + metadata|             |
  |                             |                         |             |
  |  POST /v1/jobs              |                         |             |
  |---------------------------> | simpan job + push queue |             |
  | <-------------------------- | job_id (202)            |----- job -->|
  |                             |                         |             | download
  |  GET /v1/jobs/{job_id}      |                         |             | ke storage
  |---------------------------> | status job + media URL  |             |
  | <-------------------------- |                         |             |
  |  GET signed media URL       |                         |             |
  |---------------------------> | stream file             |             |
  | <-------------------------- | binary media            |             |
```

Base URL produksi mengikuti `API_PUBLIC_BASE_URL` (contoh `https://api.example.com`).

## 2. Identitas pemanggil

Semua endpoint selain `/health`, `/v1/auth/register`, `/v1/auth/login`, `/v1/auth/google`, dan signed media URL membutuhkan identitas:

| Mode | Header | Keterangan |
|------|--------|------------|
| Terdaftar | `Authorization: Bearer <access_token>` | Token JWT dari login/register. Kuota lebih besar. |
| Anonim | `X-Device-ID: <id>` | ID acak 16–128 karakter `[A-Za-z0-9_-]`. Simpan di client (mis. localStorage) agar kuota dan kepemilikan job konsisten. |

Jangan mengirim keduanya secara bersamaan jika tidak perlu; jika `Authorization` ada, header itu yang dipakai. `X-Device-ID` yang tidak valid menghasilkan `400`.

## 3. Alur utama client

### Langkah 1 — (Opsional) Autentikasi

Anonim bisa langsung ke Langkah 2. Untuk kuota lebih besar, daftar atau login:

- `POST /v1/auth/register` → `201` `{ access_token, token_type, expires_in, user }`
- `POST /v1/auth/login` → `200` (respons sama)
- `POST /v1/auth/google` body `{ "credential": "<Google ID token>" }` → `200`
- `GET /v1/me` untuk memeriksa status sesi saat ini

Password minimal 10 karakter. Token berlaku `JWT_TTL_SECONDS` (default 86400 detik).

### Langkah 2 — Inspect URL

`POST /v1/inspect` dengan body:

```json
{ "url": "https://www.tiktok.com/@user/video/1234567890" }
```

Aturan URL yang diterima:

- Wajib `https://`
- Domain allowlist: `tiktok.com`, `instagram.com`, `instagr.am`, `threads.net`, `x.com`, `twitter.com` (termasuk subdomain)
- Tanpa username/password di URL, tanpa port kustom, tanpa IP literal, dan harus memiliki path

Respons `200`:

```json
{
  "inspection_id": "6f1c...",
  "expires_in": 900,
  "platform": "TikTok",
  "metadata": {
    "platform": "TikTok",
    "title": "Judul media",
    "is_video": true,
    "is_album": false,
    "qualities": [1080, 720, 480],
    "item_count": 1,
    "total_item_count": 1
  },
  "limits": { "max_album_items": 10 },
  "warning": null
}
```

Catatan:

- `inspection_id` berlaku `INSPECTION_TTL_SECONDS` (default 900 detik) dan **sekali pakai** — akan dihapus setelah dipakai membuat job.
- `qualities` bisa kosong (mis. foto Instagram `/p/` yang diproses `gallery-dl`); job tetap bisa dibuat tanpa `height`.
- Jika album melebihi batas item, `warning.code` bernilai `ALBUM_TRUNCATED` dan hanya `limits.max_album_items` item yang diproses.

### Langkah 3 — Buat job unduhan

`POST /v1/jobs` dengan body:

```json
{ "inspection_id": "6f1c...", "height": 720 }
```

- `height` opsional; isi salah satu nilai dari `metadata.qualities`, atau hilangkan untuk kualitas terbaik.
- Respons `202`:

```json
{
  "job_id": "a1b2...",
  "status": "queued",
  "poll_after_seconds": 2,
  "quota": { "used": 2, "limit": 5, "window": "rolling_24h" }
}
```

Error penting: `404` jika inspection tidak ada/kedaluwarsa, `429` jika kuota habis (lihat header `Retry-After`), `503` jika queue tidak tersedia.

### Langkah 4 — Polling status job

`GET /v1/jobs/{job_id}` secara berkala (mulai dari `poll_after_seconds`, mis. tiap 2–3 detik hingga timeout client ±3–5 menit).

Status:

| Status | Arti |
|--------|------|
| `queued` | Job menunggu di queue |
| `processing` | Worker sedang mengunduh |
| `completed` | Selesai; field `media` tersedia |
| `failed` | Gagal; field `error` berisi alasan |

Contoh saat `completed`:

```json
{
  "job_id": "a1b2...",
  "status": "completed",
  "platform": "TikTok",
  "title": "Judul media",
  "created_at": 1766700000.0,
  "expires_at": 1766703600.0,
  "media": [
    {
      "id": "c3d4...",
      "filename": "video.mp4",
      "mime_type": "video/mp4",
      "size_bytes": 10485760,
      "url": "https://api.example.com/v1/media/c3d4...?expires=1766700300&signature=...",
      "url_expires_at": 1766700300
    }
  ]
}
```

- Signed URL berlaku singkat (`SIGNED_URL_TTL_SECONDS`, default 300 detik). Ambil ulang `GET /v1/jobs/{job_id}` untuk mendapatkan URL baru.
- File media dihapus setelah `expires_at` (`MEDIA_TTL_SECONDS`, default 3600 detik). Setelah itu download akan `404`.
- Jika `status = failed`, `media` tidak ada dan `error` berisi pesan yang bisa ditampilkan ke pengguna.

### Langkah 5 — Unduh media

`GET <media.url>` tanpa perlu header auth (signature dan `expires` sudah menjadi otorisasi). Respons berupa file binary dengan `Content-Disposition: attachment` dan `Cache-Control: private, no-store`.

Kode error:

- `403` — signed URL kedaluwarsa atau signature tidak valid
- `404` — media tidak tersedia, job belum selesai, atau file sudah dibersihkan

### Kuota

`GET /v1/quota` (dengan header identitas) mengembalikan:

```json
{ "used": 2, "limit": 5, "remaining": 3, "window": "rolling_24h", "resets_after_seconds": 86400 }
```

Default: anonim 5 job/24 jam, terdaftar 30 job/24 jam. Batas item album default 10 (anonim) dan 20 (terdaftar).

## 4. Contoh alur lengkap (curl)

```bash
BASE=https://api.example.com
DEVICE=random-device-id-123456

# 1. Inspect
curl -sS -X POST "$BASE/v1/inspect" \
  -H "Content-Type: application/json" \
  -H "X-Device-ID: $DEVICE" \
  -d '{"url":"https://www.tiktok.com/@user/video/123"}'

# 2. Buat job (gunakan inspection_id dari respons inspect)
curl -sS -X POST "$BASE/v1/jobs" \
  -H "Content-Type: application/json" \
  -H "X-Device-ID: $DEVICE" \
  -d '{"inspection_id":"<INSPECTION_ID>","height":720}'

# 3. Poll status (ulangi sampai completed/failed)
curl -sS "$BASE/v1/jobs/<JOB_ID>" -H "X-Device-ID: $DEVICE"

# 4. Unduh media dari field media[].url
curl -L -o hasil.mp4 "<SIGNED_MEDIA_URL>"

# Cek kuota
curl -sS "$BASE/v1/quota" -H "X-Device-ID: $DEVICE"
```

Dengan akun terdaftar, ganti `X-Device-ID` dengan `Authorization: Bearer <access_token>`.

## 5. Contoh JavaScript (fetch)

```js
const BASE = "https://api.example.com";
const deviceId = localStorage.getItem("deviceId") ?? crypto.randomUUID().replaceAll("-", "");
localStorage.setItem("deviceId", deviceId);
const headers = { "Content-Type": "application/json", "X-Device-ID": deviceId };

async function download(url) {
  const inspectRes = await fetch(`${BASE}/v1/inspect`, {
    method: "POST", headers, body: JSON.stringify({ url }),
  });
  if (!inspectRes.ok) throw new Error((await inspectRes.json()).detail);
  const inspection = await inspectRes.json();

  const jobRes = await fetch(`${BASE}/v1/jobs`, {
    method: "POST", headers,
    body: JSON.stringify({ inspection_id: inspection.inspection_id }),
  });
  if (!jobRes.ok) throw new Error((await jobRes.json()).detail);
  const { job_id } = await jobRes.json();

  while (true) {
    const res = await fetch(`${BASE}/v1/jobs/${job_id}`, { headers });
    const job = await res.json();
    if (job.status === "completed") return job.media;
    if (job.status === "failed") throw new Error(job.error);
    await new Promise((r) => setTimeout(r, 2000));
  }
}
```

## 6. Format error dan batasan

- Error aplikasi: `{ "detail": "pesan" }` dengan status 4xx/5xx.
- Error validasi body (400/422 FastAPI): `detail` dapat berupa array objek validasi.
- Endpoint hanya menerima satu URL publik per request; konten privat atau yang butuh login bisa gagal dengan `422`.
- Upload dari worker dibatasi `MAX_MEDIA_BYTES` (default 512 MiB per file) dan jumlah item album sesuai batas akun.
- Jangan retry `POST /v1/jobs` dengan `inspection_id` yang sama setelah sukses karena inspection bersifat sekali pakai; lakukan `/v1/inspect` ulang.
