# KASIRKU — Restaurant & Café POS ☕🍔

Aplikasi kasir (Point of Sale) modern, clean, dan 100% offline untuk restaurant & café yang dibangun menggunakan **Kotlin**, **Jetpack Compose**, **Material 3**, **MVVM**, **Clean Architecture**, dan **Repository Pattern**. 

Aplikasi ini dibuat khusus untuk memenuhi kebutuhan **Ujian Remidi Semester Genap Tahun Akademik 2025/2026** pada mata kuliah **Bahasa Pemrograman I**.

---

## 🚀 Fitur Utama & Modul

1. **Splash Screen**: Animasi intro logo, nama aplikasi, subtitle, dan indikator loading otomatis tanpa internet.
2. **Login Screen**: Otentikasi kasir dengan akun demo, toggle show/hide password, dan penanganan pesan error.
3. **Dashboard**: Ringkasan transaksi hari ini (Total Penjualan, Total Transaksi, Produk Terjual, Pesanan Hari Ini), tombol aksi cepat (POS, Menu, Riwayat), dan daftar transaksi terakhir.
4. **Daftar Menu & Produk**: Pencarian real-time menu makanan & minuman, tab filter kategori (Semua, Makanan, Minuman), serta tombol quick-add ke keranjang.
5. **POS / Transaksi Baru**: Pemilihan menu, manajemen keranjang interaktif (tambah, kurangi, hapus item), perhitungan subtotal & total otomatis.
6. **Pembayaran & Kembalian**: Dialog pembayaran dengan tombol nominal cepat (`Rp50.000`, `Rp100.000`, `Rp150.000`, `Uang Pas`), perhitungan kembalian real-time, dan validasi uang kurang.
7. **Struk Digital (Transaction Success)**: Tampilan struk invoice belanja lengkap dengan nomor transaksi otomatis (`TRX-YYYYMMDD-XXX`), tanggal, kasir, itemized breakdown, total, uang dibayar, dan kembalian.
8. **Riwayat Transaksi**: Daftar seluruh transaksi yang telah diselesaikan (berstatus `PAID`) beserta fitur pencarian nomor transaksi.
9. **Detail Transaksi**: Tampilan detail invoice digital untuk setiap transaksi historis.
10. **100% Mode Offline**: Bebas dependency internet, tanpa backend, tanpa Firebase, tanpa database Room. Data tersimpan secara safe in-memory selama aplikasi berjalan.

---

## 🔑 Akun Demo (Demo Credentials)

Gunakan kredensial berikut untuk masuk ke dalam aplikasi:

* **Username**: `kasir`
* **Password**: `123456`

---

## 🛠️ Teknologi & Arsitektur

* **Bahasa**: Kotlin 1.9
* **UI Framework**: Jetpack Compose + Material Design 3 (Material 3)
* **Arsitektur**: Clean Architecture Sederhana (`presentation`, `domain`, `data`, `util`)
* **Design Pattern**: MVVM (Model-View-ViewModel) + Repository Pattern
* **State Management**: StateFlow / MutableStateFlow
* **Navigasi**: Navigation Compose (`NavHost`, `composable`, `Screen`)
* **Formatting**: Formatting mata uang Rupiah Indonesia (`Rp25.000`) & Date Formatter

---

## 📐 Penerapan Konsep Pemrograman Berorientasi Objek (OOP)

Aplikasi ini memperlihatkan penggunaan konsep OOP dan Kotlin Fundamentals:

1. **Class & Data Class**:
   - `Product`: Representasi entitas produk/menu makanan dan minuman.
   - `CartItem`: Encapsulation item keranjang belanja dengan fungsi perhitungan `calculateSubtotal()`.
   - `Transaction`: Representasi entitas transaksi penjualan.
2. **Enum Class**:
   - `Category`: `enum class Category { ALL, FOOD, DRINK }` untuk klasifikasi jenis produk.
3. **Interface & Abstraction**:
   - `ProductRepository`: Contract interface untuk manajemen data produk.
   - `TransactionRepository`: Contract interface untuk transaksi & agregasi statistik penjualan.
4. **Encapsulation & Business Logic**:
   - Pemisahan kalkulasi bisnis di layer UseCase (`CalculateTotalUseCase`, `CreateTransactionUseCase`, `LoginUseCase`).
5. **Collection & Array**:
   - Penggunaan `List`, `MutableList`, `filter`, `sumOf`, `find`, dan Kotlin Array `arrayOf(50000.0, 100000.0, 150000.0)` pada nominal pembayaran cepat.
6. **Sealed Hierarchy**:
   - `Screen`: Sealed class untuk mengelola rute navigasi aplikasi secara type-safe.

---

## 📁 Struktur Direktori Project

```text
com.example.kasirku
├── data
│   ├── datasource
│   │   └── DummyDataSource.kt         (In-Memory Singleton Data Store)
│   └── repository
│       ├── ProductRepositoryImpl.kt  (Repository Implementation)
│       └── TransactionRepositoryImpl.kt
│
├── domain
│   ├── model
│   │   ├── Category.kt               (Enum Class)
│   │   ├── Product.kt                (Data Class)
│   │   ├── CartItem.kt               (Data Class + Subtotal Logic)
│   │   └── Transaction.kt            (Data Class + Total Item Logic)
│   ├── repository
│   │   ├── ProductRepository.kt      (Interface Contract)
│   │   └── TransactionRepository.kt  (Interface Contract)
│   └── usecase
│       ├── LoginUseCase.kt           (Auth Logic)
│       ├── GetProductsUseCase.kt     (Filter & Search Logic)
│       ├── CalculateTotalUseCase.kt  (POS Math & Validation)
│       ├── CreateTransactionUseCase.kt (Transaction Creation)
│       └── GetTransactionsUseCase.kt (History & Lookup)
│
├── presentation
│   ├── component                     (Reusable UI Components)
│   │   ├── AppTopBar.kt
│   │   ├── ProductCard.kt
│   │   ├── CategoryChip.kt
│   │   ├── CartItemCard.kt
│   │   ├── SummaryCard.kt
│   │   ├── TransactionCard.kt
│   │   ├── EmptyState.kt
│   │   ├── LoadingState.kt
│   │   └── PrimaryButton.kt
│   ├── navigation
│   │   ├── Screen.kt                 (Sealed Navigation Routes)
│   │   └── AppNavigation.kt          (NavHost & ViewModel Binding)
│   ├── screen
│   │   ├── splash/SplashScreen.kt
│   │   ├── login/LoginScreen.kt
│   │   ├── dashboard/DashboardScreen.kt
│   │   ├── product/ProductListScreen.kt
│   │   ├── pos/PosScreen.kt
│   │   ├── payment/PaymentDialog.kt
│   │   ├── success/TransactionSuccessScreen.kt
│   │   ├── history/TransactionHistoryScreen.kt
│   │   └── detail/TransactionDetailScreen.kt
│   ├── theme
│   │   ├── Color.kt                  (Material 3 Palette)
│   │   ├── Type.kt                   (Typography System)
│   │   ├── Shape.kt                  (Corner Radius Shapes)
│   │   └── Theme.kt                  (KasirkuTheme)
│   └── viewmodel                     (StateFlow ViewModels)
│       ├── LoginViewModel.kt
│       ├── DashboardViewModel.kt
│       ├── MenuViewModel.kt
│       ├── PosViewModel.kt
│       ├── HistoryViewModel.kt
│       └── DetailViewModel.kt
│
├── util
│   ├── CurrencyFormatter.kt          (Format Rp25.000)
│   └── DateFormatter.kt              (Format Tanggal & Kode TRX)
└── MainActivity.kt
```

---

## ⚡ Cara Menjalankan Project

1. Buka **Android Studio**.
2. Pilih **Open an Existing Project** dan atur direktori ke:
   ```bash
   /Users/macbook/.gemini/antigravity-ide/scratch/kasirku
   ```
3. Biarkan Gradle melakukan Sync otomatis.
4. Jalankan perintah kompilasi di terminal jika diperlukan:
   ```bash
   ./gradlew assembleDebug
   ```
5. Jalankan aplikasi pada Emulator atau Perangkat Android fisik.
