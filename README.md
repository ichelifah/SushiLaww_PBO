# SushiLaww - Aplikasi Manajemen Restoran Sushi

SushiLaww merupakan aplikasi desktop berbasis Java yang dibuat untuk membantu proses pengelolaan restoran sushi. Aplikasi ini dikembangkan sebagai project akhir mata kuliah Pemrograman Berorientasi Objek (PBO).

Aplikasi menyediakan fitur pengelolaan menu, stok bahan baku, transaksi penjualan, dan laporan penjualan. Antarmuka aplikasi dibuat menggunakan JavaFX, sedangkan penyimpanan data dilakukan secara lokal menggunakan file.

## Teknologi yang Digunakan

- **Java JDK 21** – Bahasa pemrograman utama.
- **JavaFX 21** – Membuat antarmuka aplikasi desktop.
- **Apache Maven** – Mengelola dependency dan proses build project.
- **JUnit 5** – Melakukan pengujian unit.
- **Apache NetBeans** – IDE untuk pengembangan aplikasi.

## Fitur Aplikasi

### 1. Pengelolaan Menu
- Menampilkan daftar menu restoran.
- Menambahkan menu baru beserta resep bahan baku.
- Menghapus menu.

### 2. Pengelolaan Stok Bahan Baku
- Menampilkan daftar stok bahan baku.
- Menambahkan bahan baku baru.
- Mengubah informasi bahan baku.
- Menghapus bahan baku yang tidak digunakan dalam resep.
- Mencatat stok masuk dan stok keluar.
- Melihat riwayat perubahan stok.
- Menampilkan informasi stok bahan yang mulai menipis.

### 3. Transaksi Penjualan
- Menambahkan pesanan pelanggan.
- Menghapus pesanan terakhir.
- Menghitung total transaksi secara otomatis.
- Mengurangi stok bahan baku berdasarkan resep menu.
- Menolak transaksi apabila stok bahan tidak mencukupi.
- Menyimpan transaksi ke laporan penjualan.

### 4. Laporan Penjualan
- Menampilkan riwayat transaksi.
- Menampilkan pendapatan harian.
- Menampilkan rekap penjualan.

## Struktur Program

Project ini menerapkan konsep **Model-View-Controller (MVC)** untuk membagi tanggung jawab program.

### Model
Bagian Model menangani data dan proses utama aplikasi.

Class yang termasuk di dalamnya:
- `Produk`
- `BahanBaku`
- `Menu`
- `ItemResep`
- `DetailTransaksi`
- `Transaksi`
- `Kasir`
- `LaporanPenjualan`
- `KelolaStok`
- `StokTidakCukupException`

### View
Bagian View menangani tampilan dan interaksi pengguna menggunakan JavaFX.

- `SushiLawwApp.java`

### Controller
Bagian Controller menjadi penghubung antara tampilan dan proses pengelolaan data.

- `MenuController.java` – Mengelola penambahan dan penghapusan menu.
- `StokController.java` – Mengelola perubahan data dan stok bahan baku.
- `TransaksiController.java` – Mengelola proses pesanan dan transaksi penjualan.

### Class Pendukung
- `SushiLawwData.java` – Mengelola data aplikasi dan penyimpanan lokal.
- `Main.java` – Menyediakan versi aplikasi berbasis console.

## Cara Menjalankan Aplikasi

### Persyaratan
Pastikan perangkat sudah memiliki:
- JDK 21.
- Apache Maven.
- Apache NetBeans (opsional, jika ingin menggunakan IDE).

### Menggunakan Apache NetBeans

1. Buka Apache NetBeans.
2. Pilih **File → Open Project**.
3. Pilih folder utama project yang berisi `pom.xml`.
4. Tunggu hingga dependency Maven selesai dimuat.
5. Klik kanan project, lalu pilih **Run**.

### Menggunakan Terminal

Buka terminal pada folder yang berisi `pom.xml`, kemudian jalankan:

```bash
mvn javafx:run
```

## Cara Menjalankan Pengujian

Project menggunakan JUnit 5 untuk menguji proses bisnis, terutama pengelolaan transaksi dan stok bahan baku.

Untuk menjalankan seluruh pengujian melalui terminal, gunakan perintah:

```bash
mvn test
```

Pengujian pada `KasirTest.java` mencakup:

1. Memastikan transaksi berhasil mengurangi stok bahan baku.
2. Memastikan transaksi ditolak ketika stok tidak mencukupi.
3. Memastikan transaksi kosong tidak dapat diproses.
4. Memastikan kebutuhan bahan dari beberapa pesanan dijumlahkan dengan benar.
5. Memastikan jumlah stok negatif ditolak.

**Hasil pengujian terakhir:** 5 test dijalankan, 0 failure, 0 error, dan 0 skipped.

## Penyimpanan Data

Aplikasi menyimpan data secara lokal menggunakan file:

- `sushilaww_data.dat` – Menyimpan data aplikasi.
- `riwayat_stok.txt` – Menyimpan riwayat perubahan stok.

File tersebut akan dikelola oleh aplikasi saat dijalankan dan tidak perlu disertakan dalam repository GitHub.

## Struktur Folder Project

SushiLaww
├── src
│   ├── main
│   │   └── java
│   │       └── com.mycompany.sushilaww
│   │           ├── BahanBaku.java
│   │           ├── DetailTransaksi.java
│   │           ├── ItemResep.java
│   │           ├── Kasir.java
│   │           ├── KelolaStok.java
│   │           ├── LaporanPenjualan.java
│   │           ├── Main.java
│   │           ├── Menu.java
│   │           ├── MenuController.java
│   │           ├── Produk.java
│   │           ├── StokController.java
│   │           ├── StokTidakCukupException.java
│   │           ├── SushiLawwApp.java
│   │           ├── SushiLawwData.java
│   │           ├── Transaksi.java
│   │           └── TransaksiController.java
│   │
│   └── test
│       └── java
│           └── com.mycompany.sushilaww
│               └── KasirTest.java
│
├── .gitignore
├── nbactions.xml
├── pom.xml
└── README.md
