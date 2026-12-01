# 🎬 Sistem Manajemen Bioskop — PT.shs

Aplikasi desktop untuk mengelola operasional bioskop, mulai dari pengelolaan film, studio, jadwal tayang, pemesanan tiket, pencatatan pembayaran, hingga laporan penjualan.

## Anggota Kelompok

1. Subhil Mubarak | 140810250032
2. Sri Sukmawati | 140810250059
3. Haifa Julda Almira | 140810250071

## 1. Deskripsi Proyek

### Latar Belakang

Pengelolaan bioskop secara manual, seperti pencatatan jadwal tayang, pemilihan kursi, dan penjualan tiket, dapat menimbulkan berbagai kendala. Contohnya adalah kesalahan pencatatan pemesanan, kemungkinan kursi dipesan lebih dari sekali, serta proses rekapitulasi pendapatan yang membutuhkan waktu.

**Sistem Manajemen Bioskop PT.shs** dikembangkan sebagai aplikasi desktop untuk membantu mengelola operasional bioskop secara terpusat. Admin dapat mengelola data film, studio, dan jadwal tayang, sedangkan pelanggan dapat melihat jadwal, memilih kursi, melakukan pemesanan, mencatat pembayaran, dan melihat riwayat pemesanan.

### Tujuan

- Mempermudah pengelolaan data film, studio, dan jadwal tayang.
- Mempermudah pelanggan dalam melihat film dan jadwal yang tersedia.
- Membantu proses pemilihan kursi dan pencatatan pemesanan tiket.
- Mengurangi kemungkinan pemesanan kursi ganda pada jadwal yang sama.
- Mempermudah pencatatan pembayaran dan pembuatan tiket.
- Menyediakan laporan penjualan untuk admin.

## 2. Fungsionalitas Aplikasi

### Peran Pengguna

**Admin**
- Mengelola data film.
- Mengelola data studio.
- Mengelola jadwal tayang.
- Melihat laporan penjualan.

**Pelanggan (User)**
- Melihat daftar film dan jadwal tayang.
- Memilih kursi.
- Melakukan pemesanan tiket.
- Memilih metode pembayaran.
- Melihat riwayat pemesanan.
- Melihat tiket pemesanan.

### Tabel Fungsionalitas

| Modul | Fitur | Deskripsi | Peran |
|---|---|---|---|
| Autentikasi | Login | Masuk menggunakan email dan password sesuai akun yang terdaftar. | Semua |
| Autentikasi | Logout | Mengakhiri sesi penggunaan aplikasi. | Semua |
| Film | Lihat film | Menampilkan daftar film yang tersedia beserta informasi film. | Pelanggan |
| Film | Kelola film | Menambah, mengubah, menghapus, dan melihat data film. | Admin |
| Studio | Kelola studio | Menambah dan menghapus data studio serta mengatur tipe dan kapasitasnya. | Admin |
| Jadwal | Lihat jadwal | Menampilkan jadwal tayang berdasarkan film, tanggal, jam, studio, dan harga tiket. | Semua |
| Jadwal | Kelola jadwal | Menambahkan dan mengelola jadwal tayang film. | Admin |
| Pemesanan | Pilih kursi | Menampilkan denah kursi dan informasi kursi yang sudah terisi pada jadwal tertentu. | Pelanggan |
| Pemesanan | Buat pesanan | Menyimpan data pemesanan dan kursi yang dipilih. | Pelanggan |
| Pembayaran | Catat pembayaran | Mencatat metode, jumlah, tanggal, dan status pembayaran ke database. | Pelanggan |
| Pembayaran | Lihat tiket | Menampilkan informasi tiket berdasarkan data pemesanan. | Pelanggan |
| Riwayat | Lihat riwayat | Menampilkan daftar pemesanan milik pengguna yang sedang login. | Pelanggan |
| Laporan | Rekap penjualan | Menampilkan data penjualan dan ringkasan pendapatan berdasarkan periode. | Admin |

## 3. Alur Aplikasi

### Alur Admin

1. Admin melakukan login.
2. Admin masuk ke halaman utama admin.
3. Admin memilih menu pengelolaan film, studio, jadwal, atau laporan.
4. Admin dapat menambah, mengubah, menghapus, dan melihat data sesuai fungsi masing-masing menu.
5. Admin melakukan logout setelah selesai.

### Alur Pelanggan

1. Pelanggan melakukan login.
2. Pelanggan melihat daftar film dan jadwal tayang.
3. Pelanggan memilih film dan jadwal yang diinginkan.
4. Sistem menampilkan denah kursi berdasarkan studio dan jadwal.
5. Pelanggan memilih kursi yang tersedia.
6. Pelanggan melanjutkan ke halaman pembayaran.
7. Sistem menyimpan data pemesanan, detail kursi, dan pembayaran.
8. Pelanggan dapat melihat tiket dan riwayat pemesanan.

## 4. Rancangan Database

Database menggunakan MySQL untuk menyimpan seluruh data aplikasi.

### Tabel Utama

| Tabel | Fungsi |
|---|---|
| `user` | Menyimpan data akun pengguna dan admin. |
| `film` | Menyimpan informasi film. |
| `studio` | Menyimpan data studio bioskop. |
| `kursi` | Menyimpan daftar kursi pada setiap studio. |
| `jadwal` | Menyimpan jadwal tayang film. |
| `pemesanan` | Menyimpan data utama pemesanan tiket. |
| `detail_pemesanan` | Menyimpan kursi yang dipilih pada setiap pemesanan. |
| `pembayaran` | Menyimpan informasi pembayaran pemesanan. |

### Database View

Aplikasi juga menggunakan database view untuk menyajikan data gabungan dari beberapa tabel.

Contoh view:

- `view_riwayat`: Menyediakan informasi pemesanan untuk halaman riwayat.
- `laporan`: Menyediakan informasi semua pembayaran untuk halaman laporan.
- `jadwal_model`: Menyediakan informasi jadwal beserta judul film dan nama studio.

View digunakan untuk mempermudah pengambilan dan penyajian data tanpa harus menuliskan JOIN yang sama berulang kali.

## 5. Struktur Class dan Arsitektur Program

Aplikasi menggunakan pendekatan pemisahan tanggung jawab antara tampilan, proses bisnis, dan akses database.

### Package

| Package | Tanggung Jawab |
|---|---|
| `entity` | Menyimpan representasi objek dari tabel database. |
| `model` | Menyimpan representasi data hasil query atau database view. |
| `repository` | Menangani operasi database menggunakan JDBC dan SQL. |
| `service` | Menangani validasi dan proses bisnis aplikasi. |
| `exception` | Menyimpan kelas exception untuk penanganan kesalahan aplikasi. |
| `view` | Menangani tampilan dan interaksi pengguna menggunakan Java Swing. |

### Alur Pemrosesan Data

```text
View (Java Swing)
       |
       v
Service
       |
       v
Repository
       |
       v
Database (MySQL)
```

Untuk data hasil database view, model digunakan sebagai representasi data yang diterima dari repository.

## 6. Teknologi yang Digunakan

| Teknologi | Kegunaan |
|---|---|
| Java | Bahasa pemrograman utama. |
| Java Swing | Pembuatan antarmuka desktop. |
| MySQL | Sistem manajemen basis data. |
| JDBC | Penghubung aplikasi Java dengan MySQL. |
| NetBeans | IDE untuk pengembangan aplikasi. |
| Git & GitHub | Version control dan kolaborasi pengembangan. |

## 7. Struktur Folder Proyek

```text
Bioskop/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── mycompany/
│                   └── bioskop/
│                       ├── entity/
│                       ├── model/
│                       ├── repository/
│                       ├── service/
│                       ├── exception/
│                       └── view/
├── pom.xml
└── README.md
```

## 8. Cara Menjalankan Aplikasi

1. Pastikan Java Development Kit (JDK), NetBeans, dan MySQL sudah terpasang.
2. Buat database MySQL sesuai rancangan database proyek.
3. Import atau jalankan file SQL database yang disediakan.
4. Sesuaikan konfigurasi koneksi database pada `DatabaseUtil.java`.
5. Buka proyek melalui NetBeans.
6. Pastikan dependensi proyek sudah tersedia.
7. Jalankan aplikasi melalui class utama proyek.

## 9. Catatan Pengembangan

Proyek ini dikembangkan secara bertahap. Struktur dan fungsionalitas aplikasi dapat disesuaikan selama proses pengembangan untuk menjaga konsistensi antara implementasi program, rancangan database, dan kebutuhan sistem.