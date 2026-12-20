# Katalog Komponen Design System — Simpan

Sumber kebenaran visual: modul `:core:designsystem`, Stitch project "simpan! — Liquid Glass Design System".
Semua komponen stateless, slot-based, dan hanya membaca nilai dari `SimpanTheme`.

## Cara melihat katalog

- **Android Studio**: buka `ComponentCatalog.kt` dan komponen di `core/designsystem/.../component/`, lalu jalankan `@Preview` light/dark.
- **Screenshot test (Roborazzi + Robolectric)**:
  - Verifikasi: `./gradlew :core:designsystem:verifyRoborazziDebug`
  - Rekam ulang golden: `./gradlew :core:designsystem:recordRoborazziDebug`
  - Golden disimpan di `core/designsystem/src/test/screenshots/`:
    `catalog_light.png`, `catalog_dark.png`, `catalog_rtl.png`, `catalog_font_scale.png`.
- **Catalog composable**: `com.hahsoft.simpan.core.designsystem.catalog.ComponentCatalog`.

## Primitives

| Komponen | Deskripsi | Catatan |
|---|---|---|
| `GradientCanvas` | Background gradient ice blue → soft lavender (light/dark) | Dipakai di semua layar |
| `GlassSurface(level)` | Permukaan translucent + hairline border + scrim | `Subtle` untuk konten, `Floating` untuk elemen mengambang |
| `Modifier.hairlineBorder()` | Border 1 px konsisten | Memakai `HairlineBorder.width` berbasis density |
| `SimpanTheme` | CompositionLocal untuk colors, typography, spacing, shapes, motion, glass, sizes, state | Bridge ke `MaterialTheme`, dynamic color dimatikan |

## Komponen

| Komponen | Varian / state | Slot | Test |
|---|---|---|---|
| `SimpanButton` | `Primary`, `Secondary`, enabled/disabled | `text`, `onClick`, `leadingIcon` | `SimpanButtonTest` |
| `SimpanIconButton` | enabled/disabled, `contentDescription` wajib | `icon` | `SimpanButtonTest` |
| `SimpanBadge` | tone `Info`, `Success`, `Warning`, `Error` | `text`, `leadingIcon` | `SimpanBadgeTest` |
| `SimpanNumericBadge` | count + `maxCount` (99+) | `count` | `SimpanBadgeTest` |
| `SimpanDotBadge` | dot status | `color`, `contentDescription` | `SimpanBadgeTest` |
| `SimpanCard` | tone `Elevated`, `Action`; clickable opsional | `content` (ColumnScope) | `SimpanCardTest` |
| `SimpanInteractiveCard` | enabled/disabled, hover/press border | `title`, `meta`, `media` | `SimpanCardTest` |
| `SimpanTextField` | varian `Text`, `Pill`, `Url`; label, placeholder, hint, error, disabled | `leadingIcon` | `SimpanTextFieldTest` |
| `SimpanText` | style `Display*` … `MonoSmall` | `text`, `color`, `maxLines`, `overflow` | `SimpanTextTest` |

## Aturan pakai

1. Jangan pakai warna, spasi, radius, font, ukuran, atau motion mentah di feature; akses lewat `SimpanTheme`.
2. `modifier: Modifier = Modifier` selalu ada di posisi standar.
3. Gunakan slot API (`leadingIcon`, `content`, `media`) daripada menambah parameter boolean.
4. Touch target minimal 48 dp; `SimpanIconButton` wajib punya `contentDescription`.
5. Preview light/dark adalah kontrak visual; tambahkan screenshot bila mengubah tampilan komponen.

## Bullet & performa blur

- v1 **tanpa backdrop blur**: `GlassSurface` memakai translucency + scrim + hairline border + shadow untuk `Floating`.
- Batasi `GlassLevel.Floating` hanya untuk elemen yang benar-benar mengambang: top bar, bottom input, sheet/dialog.
- Jangan memakai `GlassLevel.Floating` atau blur di dalam item `LazyColumn`/grid.
- Pemeriksaan skeleton chat: top bar dan bottom input memakai `Floating`; bubble pesan hanya memakai token warna + hairline border tanpa glass/blur.
