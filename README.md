# 📱 My Notes App — **Sigit Kurnia Hartawan** - NIM: 123140033
Tugas 8 Pengembangan Aplikasi Mobile


---
<div align="center">

![Kotlin](https://img.shields.io/badge/Kotlin-Multiplatform-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Compose](https://img.shields.io/badge/Jetpack_Compose-Multiplatform-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![SQLDelight](https://img.shields.io/badge/SQLDelight-Database-FF6B35?style=for-the-badge)
![Koin](https://img.shields.io/badge/Koin-DI-FF9800?style=for-the-badge)

</div>


---

## 📋 Deskripsi Aplikasi

**My Notes App** adalah aplikasi catatan digital yang dibangun menggunakan **Kotlin Multiplatform (KMP)** dengan **Jetpack Compose Multiplatform** sebagai UI framework. Aplikasi ini menerapkan arsitektur **offline-first** dengan penyimpanan lokal menggunakan SQLDelight.

### Fitur Utama

| Fitur | Keterangan |
|---|---|
| 📝 **CRUD Catatan** | Tambah, lihat, edit, dan hapus catatan |
| ⭐ **Favorit** | Tandai catatan sebagai favorit |
| 🔍 **Pencarian** | Cari catatan berdasarkan judul atau isi |
| 🔃 **Sorting** | Urutkan catatan: Terbaru, Terlama, A→Z, Z→A |
| 🌙 **Dark Mode** | Tema gelap/terang |
| 🔤 **Ukuran Teks** | Pilihan font Kecil / Sedang / Besar |
| ⭐ **Filter Favorit** | Tampilkan hanya catatan berbintang |
| 📶 **Network Indicator** | Banner merah otomatis saat offline |
| 🔋 **Battery Info** | Status baterai realtime (polling 5 detik) |
| 📱 **Device Info** | Informasi perangkat & OS |
| 👤 **Profil** | Halaman profil yang bisa diedit |


## 🎬 Demo Aplikasi

[![Demo Aplikasi](https://img.shields.io/badge/▶%20Tonton%20Demo-Google%20Drive-blue?style=for-the-badge&logo=googledrive)](https://drive.google.com/file/d/1zT3utIFZ-KASSOjnp1K_-iad1lraDDXf/view?usp=drive_link)

---

## 🏗️ Architecture Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                        UI LAYER                             │
│                  (Jetpack Compose)                          │
│                                                             │
│  NotesScreen  NoteDetailScreen  AddNoteScreen  EditNote     │
│  FavoritesScreen  ProfileScreen  SettingsScreen             │
└──────────────────────┬──────────────────────────────────────┘
                       │ observes StateFlow
┌──────────────────────▼──────────────────────────────────────┐
│                    VIEWMODEL LAYER                          │
│                                                             │
│   NotesViewModel        SettingsViewModel   ProfileViewModel│
│   - displayedNotes      - settings          - uiState       │
│   - showFavoritesOnly   - isDarkMode                        │
│   - searchQuery         - sortOrder                         │
└──────────┬──────────────────────┬───────────────────────────┘
           │                      │
┌──────────▼──────────┐  ┌────────▼────────────────────────┐
│   REPOSITORY LAYER  │  │       REPOSITORY LAYER          │
│                     │  │                                 │
│   NoteRepository    │  │   SettingsRepository            │
│   - allNotes Flow   │  │   - isDarkModeFlow              │
│   - addNote()       │  │   - sortOrderFlow               │
│   - updateNote()    │  │   (persisted via Settings)      │
│   - deleteNote()    │  └──────────────┬──────────────────┘
│   - toggleFavorite()│                 │
└──────────┬──────────┘       ┌─────────▼──────────┐
           │                  │  Multiplatform     │
┌──────────▼──────────┐       │  Settings          │
│   DATA LAYER        │       │  (SharedPrefs /    │
│                     │       │   NSUserDefaults)  │
│   SQLDelight        │       └────────────────────┘
│   NotesDatabase     │
│   NoteQueries       │
│   (SQLite local)    │
└─────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│              PLATFORM-SPECIFIC (expect/actual)              │
│                                                             │
│  androidMain/          commonMain/        jvmMain/          │
│  ├─ BatteryInfo        ├─ BatteryInfo     ├─ BatteryInfo    │
│  ├─ DeviceInfo         ├─ DeviceInfo      ├─ DeviceInfo     │
│  ├─ NetworkMonitor     ├─ NetworkMonitor  ├─ NetworkMonitor │
│  └─ DatabaseDriver     └─ DatabaseDriver  └─ DatabaseDriver │
└─────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│                   DEPENDENCY INJECTION                      │
│                        (Koin)                               │
│                                                             │
│  commonModule: NotesDatabase, NoteRepository,               │
│                SettingsRepository, ViewModels               │
│  platformModule: DatabaseDriverFactory, SharedPrefs,        │
│                  DeviceInfo, NetworkMonitor, BatteryInfo     │
└─────────────────────────────────────────────────────────────┘
```

---

## 📸 Screenshot

### Network Indicator & Device Info

| Offline Indicator | Device Info di Settings |
|:---:|:---:|
| ![Offline](https://github.com/user-attachments/assets/9ff17b09-3f9f-485d-b16e-2099a5539381) | ![Device Info](https://github.com/user-attachments/assets/2b53608f-8dd1-4d23-8b23-71098e3d8af7) |
| Banner merah muncul otomatis saat tidak ada koneksi internet | Menampilkan nama perangkat, OS, versi app, dan baterai realtime |


---

## 📁 Struktur Folder

```
composeApp/
└── src/
    ├── androidMain/
    │   └── kotlin/org/example/project/
    │       ├── MainActivity.kt              # Entry point Activity
    │       ├── MyApplication.kt             # Application class (init Koin)
    │       ├── KoinHelper.android.kt        # platformModule + initKoin Android
    │       └── data/
    │           ├── BatteryInfo.android.kt   # Implementasi BatteryManager
    │           ├── DatabaseDriverFactory.android.kt
    │           ├── DeviceInfo.android.kt    # Build.MODEL, VERSION, dll
    │           └── NetworkMonitor.android.kt # ConnectivityManager + Flow
    │
    ├── commonMain/
    │   └── kotlin/org/example/project/
    │       ├── App.kt                       # NavHost, ViewModel, Drawer
    │       ├── AppModule.kt                 # commonModule Koin
    │       ├── KoinHelper.kt                # expect platformModule & initKoin
    │       ├── Platform.kt                  # expect getPlatformName()
    │       ├── Greeting.kt
    │       ├── components/
    │       │   ├── NoteCard.kt              # Card item catatan di list
    │       │   └── ProfileComponents.kt    # Warna, ProfileCard, FooterCopyright
    │       ├── data/
    │       │   ├── NoteRepository.kt        # NoteEntity, SortOrder, Repository
    │       │   ├── SettingsRepository.kt    # FontSize, SettingsRepository
    │       │   ├── BatteryInfo.kt           # expect class BatteryInfo
    │       │   ├── DatabaseDriverFactory.kt # expect class
    │       │   ├── DeviceInfo.kt            # expect class DeviceInfo
    │       │   └── NetworkMonitor.kt        # expect class NetworkMonitor
    │       ├── navigation/
    │       │   └── AppNavigation.kt         # Screen sealed class, BottomNavItem
    │       └── screens/
    │           ├── NotesScreen.kt           # List catatan + search + sort
    │           ├── NoteDetailScreen.kt      # Detail isi catatan + font size
    │           ├── AddNoteScreen.kt         # Form tambah catatan
    │           ├── EditNoteScreen.kt        # Form edit catatan
    │           ├── FavoritesScreen.kt       # Daftar catatan favorit
    │           ├── ProfileScreen.kt         # Profil mahasiswa
    │           └── SettingsScreen.kt        # Pengaturan + DeviceInfo + Battery
    │
    ├── jvmMain/
    │   └── kotlin/org/example/project/
    │       ├── main.kt                      # Entry point Desktop
    │       ├── KoinHelper.jvm.kt
    │       └── data/
    │           ├── BatteryInfo.jvm.kt
    │           ├── DatabaseDriverFactory.jvm.kt
    │           ├── DeviceInfo.jvm.kt
    │           └── NetworkMonitor.jvm.kt
    │
    └── commonTest/
        └── kotlin/org/example/project/
            └── ComposeAppCommonTest.kt
```

---

## 📱 Preview Tabel Aplikasi

| Screen | Deskripsi | Fitur Utama |
|:---:|---|---|
| 🏠 **Notes** | Halaman utama daftar catatan | Search bar, filter dan sorting, FAB tambah, tukar favorit & hapus, network banner |
| ⭐ **Favorit** | Daftar catatan berbintang | Filter otomatis `isFavorite = true`, sama dengan NotesScreen |
| 📄 **Detail Catatan** | Isi lengkap catatan | Font size dinamis (Kecil/Sedang/Besar), toggle favorit, tombol edit |
| ➕ **Tambah Catatan** | Form input catatan baru | Judul + isi, tombol simpan disabled jika judul kosong |
| ✏️ **Edit Catatan** | Form edit catatan | Pre-fill data lama, simpan dengan `vm.editNote()` |
| 👤 **Profil** | Halaman profil mahasiswa | Nama, NIM, bio, kontak, edit profil |
| ⚙️ **Pengaturan** | Konfigurasi aplikasi | Dark mode, ukuran teks, sorting, filter favorit, info perangkat, baterai realtime |

---


**© 2026 Sigit Kurnia Hartawan — 123140033 — Teknik Informatika ITERA**

</div>
