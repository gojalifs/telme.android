# AGENTS.md — Panduan Wajib untuk AI Agent

Dokumen ini adalah aturan mengikat untuk semua AI agent yang bekerja di repo ini.
Jika kode lama bertentangan dengan dokumen ini, ikuti dokumen ini untuk kode baru dan migrasikan kode lama saat menyentuhnya.
Jangan menambah library atau pola baru di luar stack yang ditetapkan tanpa persetujuan eksplisit user.

## Identitas proyek

- Aplikasi Android **Simpan** (Komunitas).
- Package/applicationId: `com.hahsoft.simpan`.
- Modul saat ini: `:app`, `:core:designsystem`, `:core:navigation`, `:core:domain`, `:core:data`, `:feature:chat`, `:feature:settings`, `:feature:media`.
- Modul baru wajib mengikuti jenis: `:feature:*` untuk fitur, `:core:*` untuk shared/domain/data.
- Semua versi dependency wajib lewat `gradle/libs.versions.toml`; jangan hardcode versi di `build.gradle.kts`.

## Stack wajib

| Area | Wajib dipakai | Jangan dipakai |
|---|---|---|
| Bahasa | Kotlin (versi catalog), Coroutines + Flow/StateFlow | RxJava/RxKotlin, Java untuk kode baru |
| UI | Jetpack Compose + Material 3, `SimpanTheme` dari `:core:designsystem` | XML layout, View system, warna/spacing mentah di feature |
| Navigasi | **Jetpack Navigation 3** (`androidx.navigation3`) | Navigation Compose 2 (`androidx.navigation:navigation-compose`, `NavController`, `NavHost`, string route) |
| Dependency Injection | **Koin** (`io.insert-koin`, Koin 4.2.x) | Hilt, Dagger, KAPT, service locator manual |
| Serialization | KotlinX Serialization (plugin Kotlin + `kotlinx-serialization-core`) | Gson, Moshi, `Serializable` Java untuk data baru |
| State UI | ViewModel + `StateFlow<UiState>` + `collectAsStateWithLifecycle()` | LiveData, mutable state global, logika bisnis di Composable |
| Test | JUnit4, Robolectric, Roborazzi, Compose UI test, `koin-test` | test framework lain tanpa persetujuan |
| Quality | ktlint, detekt, Android Lint, CI GitHub Actions | merge tanpa quality gate hijau |

| Database | **Room** (`androidx.room`, KSP `androidx.room:room-compiler`; butuh `android.disallowKotlinSourceSets=false` di `gradle.properties` untuk built-in Kotlin AGP 9) | KAPT, SQLite mentah |
| Lokal key-value | **DataStore Preferences** (`androidx.datastore:datastore-preferences`) | SharedPreferences |

Jika butuh area yang belum ditetapkan (networking, image loader), **tanya user dulu**; jangan pilih library sendiri.

## Navigasi — Navigation 3

Wajib:

- Artifact: `androidx.navigation3:navigation3-runtime`, `androidx.navigation3:navigation3-ui`, dan `androidx.lifecycle:lifecycle-viewmodel-navigation3`.
- Setiap destination adalah key type-safe: `@Serializable data class ... : NavKey` (butuh plugin `org.jetbrains.kotlin.plugin.serialization`).
- Back stack adalah state milik aplikasi/navigation layer (`rememberNavBackStack(...)` atau disimpan di ViewModel), bukan `NavController`.
- Render dengan `NavDisplay(backStack = ..., onBack = ..., entryProvider = ...)`, bukan `NavHost`.
- Integrasi Koin: gunakan artifact `io.insert-koin:koin-compose-navigation3`, deklarasikan entry di module fitur dengan `navigation<Route> { ... }`, lalu kumpulkan di `:app` dengan `koinEntryProvider()`.
- Sertakan decorator `rememberSaveableStateHolderNavEntryDecorator()` dan `rememberViewModelStoreNavEntryDecorator()` di `NavDisplay` agar ViewModel ter-scope per entry.
- API Koin Navigation 3 masih experimental: tambahkan `@OptIn(KoinExperimentalAPI::class)` di boundary yang membutuhkannya, jangan matikan opt-in global tanpa alasan.

Pola yang diharapkan:

```kotlin
@Serializable
data class ChatRoute(val conversationId: String? = null) : NavKey

val chatModule = module {
    viewModelOf(::ChatViewModel)

    navigation<ChatRoute> { route ->
        ChatRouteScreen(
            route = route,
            viewModel = koinViewModel(),
            onBack = { /* pop back stack */ },
        )
    }
}
```

Jangan mencampur Navigation 2 dan Navigation 3 dalam satu aplikasi.

## Dependency Injection — Koin

Wajib:

- Gunakan `koin-bom` dan artifact Koin 4.2.x: `koin-android`, `koin-androidx-compose`, `koin-compose-navigation3`.
- Inisialisasi Koin sekali di `Application` (`startKoin { androidContext(this@SimpanApplication); modules(appModules()) }`); daftarkan Application di manifest.
- Satu module Koin per fitur/core (`chatModule`, `designSystemModule`, dst.); `:app` hanya merakit daftar module.
- Definisikan dependency dengan DSL constructor (`singleOf(::Repo)`, `factoryOf(::UseCase)`, `viewModelOf(::ViewModel)`).
- Inject ViewModel di Composable dengan `koinViewModel()` sebagai default parameter; inject dependency lain dengan `koinInject()` hanya bila memang perlu.
- Jangan memanggil `GlobalContext.get().get()` atau `get()` Koin di Composable/UI.
- Test Koin memakai `koin-test` + start Koin dengan module test; verifikasi module dengan `verify()`.

Jangan memakai Hilt/Dagger atau annotation processor KAPT.

## UI dan design system

- Semua composable fitur wajib memakai komponen dan token dari `:core:designsystem` (`SimpanTheme.colors`, `spacing`, `shapes`, `typography`, `motion`, `sizes`, `glass`, `state`).
- Jangan hardcode `Color(0x...)`, dp, sp, radius, atau durasi animasi di `:feature:*`/`:app`.
- Ikuti pola komponen yang ada: `modifier: Modifier = Modifier`, slot API, state hoisting, tanpa logika bisnis di Composable.
- `GlassLevel.Floating` hanya untuk elemen mengambang (top bar, bottom input, sheet/dialog); jangan dipakai di item list/grid.
- Teks dan ikon wajib memenuhi aksesibilitas (`contentDescription` untuk ikon tanpa label).

## Arsitektur

- Alur: Composable -> ViewModel -> UseCase/Repository -> Data source.
- ViewModel mengekspos `StateFlow<UiState>` immutable dan menerima event lewat method; Composable mengumpulkan state dengan `collectAsStateWithLifecycle()`.
- Feature tidak boleh mengakses data source secara langsung; lewat repository/use case.
- `:feature:*` boleh bergantung pada `:core:*`; jangan ada dependency langsung antar-feature.
- `:app` bertanggung jawab atas wiring navigasi, Koin module, dan Application.

## Testing dan quality gate

Setiap perubahan wajib lulus:

```bash
./gradlew ktlintCheck detekt \
  :app:lintDebug :core:designsystem:lintDebug :core:navigation:lintDebug :core:domain:lintDebug :core:data:lintDebug \
  :feature:chat:lintDebug :feature:settings:lintDebug :feature:media:lintDebug \
  :app:assembleDebug \
  :app:testDebugUnitTest :core:designsystem:testDebugUnitTest \
  :core:navigation:testDebugUnitTest :core:domain:testDebugUnitTest :core:data:testDebugUnitTest \
  :feature:chat:testDebugUnitTest :feature:settings:testDebugUnitTest :feature:media:testDebugUnitTest \
  jacocoCoverageVerification \
  :core:designsystem:verifyRoborazziDebug
```

- Tambah test untuk logika/token/komponen baru.
- `jacocoCoverageVerification` menegakkan **100% line coverage** pada kode logika (use case, repository, ViewModel, token/enum, navigation state/actions). Pengecualian hanya untuk artifact compiler/generated & UI glue: `*Kt` (file facade, composable, preview, Koin module), `*Route` (NavKey `@Serializable`), `*Activity`/`*Application`, `*Companion`, `*serializer`, `*DefaultImpls`. Lapisan UI diverifikasi lewat Compose UI test (Robolectric) dan Roborazzi; alur penuh lewat `:app:connectedDebugAndroidTest` (emulator/device).
- Perubahan tampilan komponen design system wajib menyertakan update screenshot test di `core/designsystem/src/test/screenshots/` (rekam dengan `./gradlew :core:designsystem:recordRoborazziDebug`, verifikasi dengan `verifyRoborazziDebug`).
- Jangan commit secret/API key atau file lokal (`opencode.jsonc`, `local.properties`).

## Checklist sebelum selesai

- [ ] Tidak ada library di luar stack wajib (khususnya Nav2/Hilt).
- [ ] Versi baru masuk `gradle/libs.versions.toml`.
- [ ] Navigasi baru memakai Navigation 3 dengan key `@Serializable` + `NavKey`.
- [ ] DI memakai Koin module per fitur; tidak ada service locator manual.
- [ ] UI memakai komponen/token `SimpanTheme`; tidak ada nilai mentah.
- [ ] Test dan seluruh quality gate di atas hijau.
