# Plan Implementasi Design System — Telme Android

Status: Phase 0–7 selesai; fitur `:feature:chat`, `:feature:settings`, `:feature:media` + layer domain/data (Room + DataStore) + quality gate lengkap selesai
Sumber desain: Stitch project `projects/12907798403550808431` ("Telme"), design system `assets/canvas_node_node_299274127993336509` — **"simpan! — Liquid Glass Design System"**.

## 1. Konteks

- Repo: Android, Kotlin, Jetpack Compose, satu modul `:app`.
- Package dan applicationId tetap `com.hahsoft.simpan` (tidak di-rename).
- Prefix API design system: `Simpan*` / `SimpanTheme`.
- Design system Stitch: Liquid Glass, soft daylight/nocturne palette, tipografi Alata + Instrument Sans + Red Hat Mono, radius 6–24/full, spasi 4/8/12/16/24/32, motion 120/220/150 ms.
- Kondisi awal (saat plan dibuat):
  - `app/src/main/java/com/hahsoft/simpan/ui/theme/Theme.kt` memakai skema ungu default dan `dynamicColor = true`.
  - Belum ada layer token, modul design system, atau komponen reusable.
  - `MainActivity` menampilkan layar template.
- Kondisi saat ini: seluruh target di bawah sudah terimplementasi; lihat Bagian 10.

Tujuan: menjadikan design system Stitch sebagai satu-satunya sumber kebenaran visual, dengan arsitektur yang siap tumbuh (clean code, modular, testable) tanpa over-engineering di awal.

## 2. Keputusan yang sudah ditetapkan

| Keputusan | Nilai |
|---|---|
| Nama package | Tetap `com.hahsoft.simpan` |
| Prefix tema/komponen | `SimpanTheme`, `SimpanColors`, `SimpanButton`, dst. |
| Dynamic color | Dimatikan (`dynamicColor = false`) |
| Font | Dibundel di `res/font` (Alata, Instrument Sans, Red Hat Mono) + lisensi OFL |
| Blur | v1 tanpa blur (translucent + border + scrim); v2 opsional untuk elemen floating |
| Modularisasi | `:app`, `:core:designsystem`, `:core:navigation`, `:core:domain`, `:core:data`, `:feature:chat`, `:feature:settings`, `:feature:media` |
| Navigasi | Jetpack Navigation 3 (`androidx.navigation3`); key `@Serializable : NavKey`; `NavigationActions` untuk antar-feature |
| DI | Koin 4.2.x (`koin-android`, `koin-androidx-compose`, `koin-compose-navigation3`), satu module per fitur/core |

## 3. Target arsitektur

### 3.1 End-state module

```
:app                     -> composition root, navigation, DI wiring
:core:designsystem       -> token, theme, primitive, komponen UI (selesai)
:core:navigation         -> Navigator, NavigationActions, NavigationState (selesai)
:core:domain             -> model, use case, repository interface (pure Kotlin, selesai)
:core:data               -> implementasi repository in-memory (selesai)
:feature:chat            -> selesai
:feature:media           -> selesai
:feature:settings        -> selesai
```

### 3.2 Aturan dependensi

```
:feature:*          -> :core:domain, :core:designsystem, :core:navigation
:core:data          -> :core:domain
:app                -> semua feature + :core:data
:core:designsystem  -> hanya AndroidX/Compose (tidak tahu domain/data/feature)
```

Aturan tambahan:
- `:core:designsystem` tidak boleh mengimpor model domain atau logic bisnis.
- Feature tidak boleh memakai warna/ukuran/font mentah; wajib lewat `SimpanTheme`.
- `:app` tidak berisi komponen UI reusable; hanya wiring dan navigation.

### 3.3 Struktur paket `:core:designsystem`

```
core/designsystem/src/main/java/com/hahsoft/simpan/core/designsystem/
├── token/
│   ├── ColorTokens.kt          # raw palette light/dark + gradient
│   ├── TypographyTokens.kt     # font family, size, weight, line-height, tracking
│   ├── SpacingTokens.kt
│   ├── ShapeTokens.kt
│   ├── MotionTokens.kt
│   ├── GlassTokens.kt
│   ├── SizesTokens.kt
│   └── StateTokens.kt
├── theme/
│   ├── SimpanTheme.kt          # composable + object accessor
│   ├── SimpanColors.kt         # extended colors + CompositionLocal
│   ├── SimpanTypography.kt
│   ├── SimpanSpacing.kt
│   ├── SimpanShapes.kt
│   ├── SimpanMotion.kt
│   ├── SimpanGlass.kt
│   ├── SimpanSizes.kt
│   └── SimpanState.kt
├── primitive/
│   ├── GradientCanvas.kt
│   ├── GlassSurface.kt
│   └── HairlineBorder.kt
├── component/
│   ├── button/SimpanButton.kt
│   ├── badge/SimpanBadge.kt
│   ├── card/SimpanCard.kt
│   ├── input/SimpanTextField.kt
│   └── text/SimpanText.kt
└── preview/
    ├── SimpanPreview.kt
    └── PreviewData.kt
```

## 4. Layer design system

### 4.1 Token layer — single source of truth

Semua nilai mentah hanya boleh berada di `token/`.

```kotlin
@Immutable
data class SimpanColors(
    val primary: Color,
    val onPrimary: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val surfaceContainerLow: Color,
    val surfaceContainer: Color,
    val outline: Color,
    val outlineVariant: Color,
    val outgoingBubble: Color,
    val onOutgoingBubble: Color,
    val incomingBubble: Color,
    val onIncomingBubble: Color,
    val info: Color, val onInfo: Color,
    val success: Color, val onSuccess: Color,
    val warning: Color, val onWarning: Color,
    val errorSoft: Color, val onErrorSoft: Color,
    val canvasGradient: List<Color>,
)
```

Catatan:
- Token `error` Stitch (`#FFE1E6` light, `#4A222B` dark) adalah soft container, bukan `ColorScheme.error` Material3. Map ke `errorContainer`/`onErrorContainer`, dan sediakan `error` kuat terpisah untuk teks/ikon.
- `designMd` menetapkan background `#F4F6FA` (light) dan `#12161F` (dark). Manifest harness menulis `#FFFFFF`; gunakan `designMd` sebagai kanonik.
- Dynamic color dimatikan agar brand color tidak tertimpa.

### 4.2 Theme layer — akses terpusat

```kotlin
object SimpanTheme {
    val colors: SimpanColors
        @Composable @ReadOnlyComposable get() = LocalSimpanColors.current
    val typography: SimpanTypography
        @Composable @ReadOnlyComposable get() = LocalSimpanTypography.current
    val spacing: SimpanSpacing
        @Composable @ReadOnlyComposable get() = LocalSimpanSpacing.current
    val shapes: SimpanShapes
        @Composable @ReadOnlyComposable get() = LocalSimpanShapes.current
    val motion: SimpanMotion
        @Composable @ReadOnlyComposable get() = LocalSimpanMotion.current
}
```

`SimpanTheme(darkTheme, content)` membungkus `MaterialTheme` agar komponen Material3 yang belum dimigrasi tetap berfungsi. Mapping ke Material3 hanya untuk slot standar; token yang tidak ada di M3 (bubble, status soft, spacing, motion) lewat `CompositionLocal`.

### 4.3 Primitive layer

- `GradientCanvas`: background gradient ice blue → soft lavender, dipakai konsisten di semua layar.
- `GlassSurface(level = Subtle | Floating)`:
  - v1: translucent color + hairline border + scrim, tanpa blur. Aman untuk semua API dan hemat GPU.
  - v2 opsional: backdrop blur hanya untuk `Floating` (top bar, bottom input, sheet) via Haze/RenderEffect, fallback ke v1 di bawah API 31.
  - Larangan: blur di dalam item `LazyColumn`/grid.
- `HairlineBorder`: border 1 px konsisten.

Abstraksi ini memastikan implementasi blur bisa diganti tanpa mengubah feature.

### 4.4 Component layer

Komponen stateless, slot-based, tanpa ViewModel atau logic bisnis.

```kotlin
@Composable
fun SimpanButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: SimpanButtonVariant = SimpanButtonVariant.Primary,
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null,
)
```

Target komponen dari Stitch:
- Button: primary, secondary, icon, with-icon, disabled
- Badge: status (info/success/warning/error), numeric, dot
- Card: elevated/glass bubble, action, interactive
- Input: text, with-icon (pill, mono untuk URL)
- Typography wrappers: display, headline, body, label, mono

Setiap komponen wajib memiliki `@Preview` light/dark dan minimal satu Compose UI test untuk state penting.

## 5. Pemetaan token

### 5.1 Warna

| Stitch | Compose |
|---|---|
| `primary` `#4361EE` / `#8EA4FF` | `ColorScheme.primary` |
| `on-primary` | `ColorScheme.onPrimary` |
| `primary-container` | `ColorScheme.primaryContainer` |
| `background` `#F4F6FA` / `#12161F` | `ColorScheme.background` |
| `surface` `#FFFFFF` / `#202838` | `ColorScheme.surface` |
| `surface-variant` | `ColorScheme.surfaceVariant` |
| `surface-container` | `ColorScheme.surfaceContainer` |
| `outline`, `outline-variant` | `ColorScheme.outline`, `outlineVariant` |
| `error` (soft) | `ColorScheme.errorContainer` + `SimpanColors.errorSoft` |
| `outgoing-bubble`, `incoming-bubble` | `SimpanColors` extended |
| `info`, `success`, `warning` | `SimpanColors` extended |

### 5.2 Tipografi

| Stitch | Compose |
|---|---|
| `display-lg` 36/44 Alata | `displayLarge` |
| `display-lg-mobile` 28/34 Alata | `displayMedium` |
| `headline-lg` 24/32 Alata | `headlineLarge` |
| `headline-md` 20/28 Alata | `headlineMedium` |
| `title-md` 16/22 600 Instrument Sans | `titleMedium` |
| `body-md` 14/21 Instrument Sans | `bodyLarge` (skala custom) |
| `body-sm` 13/18 Instrument Sans | `bodyMedium` |
| `label-lg` 14/20 600 Instrument Sans | `labelLarge` |
| `label-sm` 11/16 600 Instrument Sans | `labelSmall` |
| `mono-sm` 12/16 Red Hat Mono | `SimpanTypography.monoSmall` |

### 5.3 Spasi, radius, motion

Spasi: `gutter-xs 4`, `sm 8`, `md 12`, `lg 16`, `xl 24`, `section 32`, `page-margin 16`.

Radius: `sm 6`, `default 10`, `md 12`, `lg 16`, `xl 20`, `2xl 24`, `full`.

Motion:
- state-change: 120 ms, ease-out
- surface-enter: 220 ms, cubic-bezier(0.2, 0, 0, 1)
- surface-exit: 150 ms, cubic-bezier(0.3, 0, 1, 1)

## 6. Prinsip clean code

1. Single source of truth: token hanya di `token/`, tidak ada duplikasi nilai.
2. Immutable dan `@Immutable` untuk semua data token.
3. Stateless composable: state di-hoist ke caller; design system tidak menyimpan state bisnis.
4. `modifier: Modifier = Modifier` selalu ada di posisi standar.
5. Slot API (`leadingIcon`, `content`, `trailing`) daripada banyak parameter boolean.
6. Tidak ada hardcoded warna, spasi, radius, atau font di feature.
7. Dependency inversion: efek glass/blur disembunyikan di balik `GlassSurface`.
8. Public API kecil; implementasi `internal` bila memungkinkan.
9. Preview sebagai kontrak visual: light, dark, font scale besar, RTL.
10. Accessibility: touch target minimal 48 dp, kontras teks di atas kaca, `contentDescription`, dukungan `fontScale`.

## 7. Roadmap implementasi

### Phase 0 — Keputusan
- [x] Package tetap `com.hahsoft.simpan`.
- [x] Prefix `Simpan*`.
- [x] Dynamic color dimatikan.
- [x] Font dibundel.
- [x] Blur v1 tanpa blur, v2 opsional.
- [x] DI: Koin 4.2.x (keputusan awal ditunda, diterapkan saat feature pertama dibuat).

### Phase 1 — Scaffolding
- [x] Buat modul `:core:designsystem`.
- [x] Tambah dependency ke version catalog: Compose foundation, material3, ui-tooling, material-icons-extended, lifecycle, testing.
- [x] `:app` depends on `:core:designsystem`.
- [x] Acceptance: build green, belum ada perubahan visual.

### Phase 2 — Token
- [x] Implement `ColorTokens`, `TypographyTokens`, `SpacingTokens`, `ShapeTokens`, `MotionTokens`.
- [x] Nilai token diselaraskan dengan `designMd` Stitch (warna, tipografi + letter-spacing, shape `full` 9999dp, motion easing).
- [x] Font dibundel di `res/font` (Alata, Instrument Sans, Red Hat Mono) + lisensi OFL di `assets/licenses`.
- [x] Acceptance: compile, unit test mapping token + kontras AA.

### Phase 3 — Theme
- [x] `SimpanTheme`, extended colors/typography/spacing/shapes/motion.
- [x] Bridge ke `MaterialTheme`, matikan dynamic color.
- [x] Preview light/dark.
- [x] Ganti `Theme.kt` lama; hapus warna ungu template.
- [x] Acceptance: aplikasi berjalan dengan background dan tipografi baru.

### Phase 4 — Primitive
- [x] `GradientCanvas`, `GlassSurface` (v1), `HairlineBorder`.
- [x] Acceptance: demo screen kecil memvalidasi visual glass dan gradient.

### Phase 5 — Komponen
- [x] Button → Badge → Card → Input → Typography wrappers.
- [x] Setiap komponen: preview light/dark, disabled state, UI test semantics.
- [x] Acceptance: komponen cocok dengan HTML sticker sheet Stitch; test hijau (Robolectric + Compose UI test).

### Phase 6 — Adopsi
- [x] `MainActivity` memakai `SimpanTheme` baru dan `GradientCanvas` (lewat `ChatRoute`).
- [x] Buat skeleton layar chat memakai komponen: top bar glass, bubble, bottom input pill.
- [x] Hapus `colors.xml` template; `themes.xml` tetap minimal karena masih dirujuk manifest.
- [x] Acceptance: layar pertama konsisten dengan design system.

### Phase 7 — Hardening
- [x] ktlint + detekt + Android Lint.
- [x] Screenshot test (Roborazzi + Robolectric) light/dark/RTL/font-scale.
- [x] Cek performa blur; batasi hanya elemen floating (v1 tanpa blur; `Floating` hanya top bar/input/sheet).
- [x] Dokumentasi katalog komponen (`docs/component-catalog.md`).
- [x] CI menjalankan lint, unit test, dan screenshot test (`.github/workflows/ci.yml`).
- [x] Acceptance: CI menjalankan lint, unit test, dan screenshot test.

## 8. Testing dan quality gates

- Unit test: mapping token, kontras warna minimal 4.5:1 untuk teks normal.
- Compose UI test: enabled/disabled, klik, semantics role, content description.
- Screenshot test: semua komponen light/dark + RTL + font scale via Roborazzi (golden di `core/designsystem/src/test/screenshots/`).
- Kualitas kode: ktlint (format), detekt (kompleksitas/naming), Android Lint.
- Architecture test (`ArchitectureTest` berbasis source scanning, tanpa library tambahan): larang `Color(0x` di luar `token/`, dp/sp mentah di `:feature:*`/`:app`, Nav2, Hilt/Dagger, legacy state, dan pelanggaran layer.
- Coverage: `jacocoCoverageVerification` menegakkan 100% line coverage pada kode logika.
- CI: `ktlintCheck`, `detekt`, `lintDebug`, `assembleDebug`, unit test, `jacocoCoverageVerification`, `verifyRoborazziDebug`, dan job emulator `:app:connectedDebugAndroidTest`.

## 9. Risiko dan mitigasi

| Risiko | Mitigasi |
|---|---|
| Backdrop blur tidak native di Compose | Abstraksi `GlassSurface`; v1 tanpa blur; Haze untuk floating saja |
| Blur berat di API < 31 | Fallback translucent; batasi elemen floating |
| Font tidak konsisten | Bundle font + lisensi OFL |
| Dynamic color menimpa brand | `dynamicColor = false` |
| Token `error` Stitch rancu dengan M3 | Pisahkan `errorSoft`/`errorContainer` vs `error` kuat |
| Over-modularisasi terlalu dini | Bertahap: mulai dari `:core:designsystem`, lalu core/feature saat kebutuhan muncul (ditegakkan architecture test) |
| Nama proyek Telme vs package simpan | Package tetap `simpan`; branding aplikasi bisa diubah lewat `strings.xml` |

## 10. Progress & langkah berikutnya

| Item | Status |
|---|---|
| Design system Phase 0–7 (token, theme, primitive, komponen, adopsi, hardening) | Selesai |
| `:core:navigation` (Navigation 3 + `NavigationActions`) | Selesai |
| `:core:domain` + `:core:data` (chat, settings, media) | Selesai (Room + DataStore Preferences) |
| `:feature:chat`, `:feature:settings`, `:feature:media` | Selesai |
| Unit test + 100% line coverage (`jacocoCoverageVerification`) | Selesai |
| Compose UI test (Robolectric) + Roborazzi + instrumented test | Selesai |
| Architecture test + CI | Selesai |
| Implementasi repository nyata (Room + DataStore Preferences) | Selesai |

Roadmap design system Phase 0–7 selesai. Fitur `:feature:chat`, `:feature:settings`, dan `:feature:media` sudah memakai Navigation 3 + Koin + `SimpanTheme`, dengan data dipisahkan ke `:core:domain` (model, repository interface, use case) dan `:core:data` (Room + DataStore Preferences). Navigasi antar-feature lewat `NavigationActions` di `:core:navigation` tanpa dependency antar-feature. Quality gate mencakup 100% line coverage (`jacocoCoverageVerification`), Compose UI test, Roborazzi, instrumented test `:app:connectedDebugAndroidTest`, dan architecture test berbasis source scanning.
