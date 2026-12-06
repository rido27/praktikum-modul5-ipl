# PRODUCT REQUIREMENTS DOCUMENT (PRD)
# APLIKASI KASIR SEDERHANA

## 1. Informasi Proyek

- Nama Aplikasi: Aplikasi Kasir Sederhana
- Studi Kasus: Penjualan GeForce GTX 1060Ti
- Bahasa Pemrograman: Java
- Arsitektur: Model-View-Controller (MVC)
- Platform: Console Application
- IDE: Visual Studio Code
- Input: Java Scanner
- Penyimpanan: Memori selama program berjalan

## 2. Latar Belakang

Aplikasi Kasir merupakan program sederhana yang digunakan untuk membantu proses transaksi penjualan barang. Berdasarkan Tugas 2 Praktikum Modul 3, aplikasi ini menggunakan bahasa pemrograman Java dan menerapkan pola arsitektur Model-View-Controller (MVC).

Program mengelola barang GeForce GTX 1060Ti dengan harga Rp3.000 dan stok awal sebanyak 10 unit. Kasir memasukkan jumlah barang yang dibeli, kemudian sistem menghitung total pembayaran dan mengurangi stok setelah transaksi berhasil.

Pengembangan pada Modul 5 bertujuan menyusun dokumentasi kebutuhan dan rencana implementasi menggunakan metode Disciplined Vibe Coding agar proses pengembangan lebih terstruktur.

## 3. Tujuan Aplikasi

1. Mempermudah proses transaksi penjualan barang.
2. Menampilkan informasi nama, harga, dan stok barang.
3. Menghitung total pembayaran secara otomatis.
4. Memvalidasi jumlah pembelian.
5. Memastikan jumlah pembelian tidak melebihi stok.
6. Mengurangi stok setelah transaksi berhasil.
7. Mendukung transaksi secara berulang.
8. Menampilkan informasi hasil transaksi dan stok terbaru.

## 4. Target Pengguna

### 4.1 Kasir

Kasir merupakan pengguna yang menjalankan aplikasi untuk memproses pembelian barang.

Hak akses:
- Melihat informasi barang.
- Memasukkan jumlah barang yang dibeli.
- Melihat total pembayaran.
- Melihat pesan keberhasilan transaksi.
- Melihat pesan kesalahan jika transaksi gagal.
- Melihat stok barang terbaru.
- Melakukan transaksi berikutnya.

## 5. Ruang Lingkup Aplikasi

### 5.1 Fitur Utama

1. Menampilkan informasi barang.
2. Menerima input jumlah pembelian.
3. Menghitung total pembayaran.
4. Memvalidasi jumlah pembelian.
5. Memvalidasi ketersediaan stok.
6. Menolak transaksi jika stok tidak mencukupi.
7. Mengurangi stok setelah transaksi berhasil.
8. Menampilkan hasil transaksi.
9. Menampilkan stok terbaru.
10. Menjalankan transaksi secara berulang.
11. Menyediakan pilihan untuk mengakhiri program.

### 5.2 Data Awal Barang

| Atribut | Nilai |
|---|---|
| Nama Barang | GeForce GTX 1060Ti |
| Harga | Rp3.000 |
| Stok Awal | 10 unit |

### 5.3 Aturan Bisnis

1. Jumlah pembelian harus lebih besar dari nol.
2. Jumlah pembelian tidak boleh melebihi stok tersedia.
3. Jika stok tidak mencukupi, transaksi ditolak sepenuhnya.
4. Stok tidak berubah apabila transaksi gagal.
5. Total pembayaran dihitung dari jumlah pembelian dikalikan harga barang.
6. Pembayaran hanya menampilkan total pembayaran.
7. Sistem tidak menghitung uang kembalian.
8. Setelah transaksi berhasil, stok otomatis berkurang.
9. Setelah transaksi selesai, kasir dapat melakukan transaksi berikutnya.
10. Program berhenti apabila kasir memilih keluar.

### 5.4 Batasan Aplikasi

1. Aplikasi berjalan melalui terminal atau console.
2. Aplikasi menggunakan bahasa pemrograman Java.
3. Input pengguna menggunakan Scanner.
4. Versi awal hanya mengelola satu jenis barang.
5. Data barang disimpan sementara selama program berjalan.
6. Sistem belum menggunakan database.
7. Sistem belum menyediakan login pengguna.
8. Sistem belum menyediakan pembayaran online.
9. Sistem belum menyediakan pencetakan struk.
10. Sistem belum menyediakan riwayat transaksi permanen.

## 6. Core User Flows

### 6.1 Alur Menampilkan Informasi Barang

1. Kasir menjalankan aplikasi.
2. Sistem membuat objek Barang.
3. Sistem membuat objek BarangView.
4. Sistem membuat objek BarangController.
5. Controller mengambil informasi barang dari Model.
6. View menampilkan nama barang, harga, dan stok.

### 6.2 Alur Transaksi Berhasil

1. Kasir melihat informasi barang.
2. Kasir memasukkan jumlah pembelian.
3. Controller menerima input pembelian.
4. Sistem memvalidasi jumlah pembelian.
5. Sistem memeriksa ketersediaan stok.
6. Jika stok mencukupi, sistem menghitung total pembayaran.
7. Model mengurangi stok sesuai jumlah pembelian.
8. View menampilkan pesan transaksi berhasil.
9. View menampilkan total pembayaran.
10. Sistem menampilkan stok terbaru.
11. Sistem kembali meminta input pembelian untuk transaksi berikutnya.

### 6.3 Alur Transaksi Gagal karena Stok

1. Kasir memasukkan jumlah pembelian.
2. Controller memeriksa jumlah pembelian.
3. Sistem membandingkan jumlah pembelian dengan stok tersedia.
4. Jika jumlah pembelian melebihi stok, sistem menolak transaksi.
5. View menampilkan pesan stok tidak mencukupi.
6. Stok tidak mengalami perubahan.
7. Sistem kembali ke proses transaksi berikutnya.

### 6.4 Alur Input Tidak Valid

1. Sistem meminta kasir memasukkan jumlah pembelian.
2. Kasir memasukkan nilai yang bukan angka.
3. Sistem menampilkan pesan kesalahan.
4. Sistem meminta kasir memasukkan ulang jumlah pembelian.
5. Program tetap berjalan.

### 6.5 Alur Mengakhiri Program

1. Kasir memilih pilihan keluar.
2. Sistem menghentikan proses transaksi.
3. Program selesai dijalankan.

## 7. Data Model

### 7.1 Class Barang (Model)

Class Barang bertanggung jawab menyimpan dan mengelola informasi barang.

Atribut:
- nama: String
- harga: int
- stok: int

Method:
- Barang(String nama, int harga, int stok)
- getNama(): String
- setNama(String nama): void
- getHarga(): int
- setHarga(int harga): void
- getStok(): int
- setStok(int stok): void
- hitungPembayaran(int qty): int
- kurangiStok(int qty): void

Tanggung jawab:
- Menyimpan data barang.
- Menghitung total pembayaran.
- Mengurangi stok barang.
- Menjaga agar stok tidak bernilai negatif.

### 7.2 Class BarangView (View)

Class BarangView bertanggung jawab menampilkan informasi kepada pengguna.

Method:
- tampilkanBarang(Barang barang): void
- tampilkanPembayaran(int total): void
- tampilkanPesan(String pesan): void

Tanggung jawab:
- Menampilkan informasi barang.
- Menampilkan total pembayaran.
- Menampilkan pesan keberhasilan atau kesalahan transaksi.
- Menampilkan informasi stok terbaru.

### 7.3 Class BarangController (Controller)

Class BarangController bertanggung jawab mengatur alur transaksi dan menghubungkan Model dengan View.

Atribut:
- model: Barang
- view: BarangView

Method:
- BarangController(Barang model, BarangView view)
- updateView(): void
- transaksiPembelian(int qty): void

Tanggung jawab:
- Menerima proses transaksi.
- Memvalidasi jumlah pembelian.
- Memeriksa ketersediaan stok.
- Mengatur perhitungan pembayaran.
- Mengatur pengurangan stok setelah transaksi berhasil.
- Mengirim informasi kepada View.

### 7.4 Class Kasir (Main Program)

Class Kasir merupakan titik awal program.

Tanggung jawab:
- Membuat objek Barang.
- Membuat objek BarangView.
- Membuat objek BarangController.
- Menerima input menggunakan Scanner.
- Menjalankan transaksi secara berulang.
- Menyediakan pilihan keluar dari program.

## 8. Hubungan Antarclass

1. Kasir membuat objek Barang sebagai Model.
2. Kasir membuat objek BarangView sebagai View.
3. Kasir membuat objek BarangController sebagai Controller.
4. BarangController memiliki hubungan dengan Barang.
5. BarangController memiliki hubungan dengan BarangView.
6. BarangView menerima objek Barang untuk menampilkan informasi.
7. Controller menjadi penghubung antara Model dan View.

## 9. Tech Stack & Constraints

### 9.1 Teknologi

- Bahasa Pemrograman: Java.
- JDK: Java 17 atau lebih baru.
- IDE: Visual Studio Code.
- Input: Java Scanner.
- Output: System.out.println().
- Version Control: Git dan GitHub.

### 9.2 Arsitektur MVC

**Model**
- Mengelola nama, harga, dan stok barang.
- Menghitung total pembayaran.
- Mengurangi stok barang.

**View**
- Menampilkan informasi barang.
- Menampilkan total pembayaran.
- Menampilkan pesan transaksi.

**Controller**
- Menerima proses transaksi.
- Memvalidasi jumlah pembelian.
- Memeriksa ketersediaan stok.
- Mengatur interaksi Model dan View.

**Main Program**
- Menginisialisasi seluruh objek.
- Mengelola input Scanner.
- Mengatur perulangan transaksi dan pilihan keluar.

### 9.3 Constraints

1. Setiap class memiliki tanggung jawab yang jelas.
2. Logika perhitungan dan pengelolaan stok berada di Model.
3. Tampilan informasi berada di View.
4. Proses transaksi dan validasi berada di Controller.
5. Main program hanya mengatur inisialisasi dan alur input.
6. Menggunakan penamaan class PascalCase.
7. Menggunakan penamaan method camelCase.
8. Input harus divalidasi sebelum transaksi diproses.
9. Stok tidak boleh berkurang jika transaksi gagal.
10. Tidak mencampurkan logika tampilan dengan Model.
11. Tidak menambahkan database atau fitur di luar ruang lingkup.

## 10. Acceptance Criteria

### AC-01: Informasi Barang
- Sistem menampilkan nama GeForce GTX 1060Ti.
- Sistem menampilkan harga Rp3.000.
- Sistem menampilkan stok awal 10 unit.

### AC-02: Transaksi Berhasil
- Sistem menerima jumlah pembelian yang valid.
- Sistem menghitung total pembayaran dengan benar.
- Sistem mengurangi stok sesuai jumlah pembelian.
- Sistem menampilkan pesan transaksi berhasil.
- Sistem menampilkan stok terbaru.

### AC-03: Validasi Pembelian
- Input nol harus ditolak.
- Input negatif harus ditolak.
- Input bukan angka harus meminta input ulang.
- Input yang melebihi stok harus ditolak.

### AC-04: Pengelolaan Stok
- Stok berkurang setelah transaksi berhasil.
- Stok tidak berubah jika transaksi gagal.
- Stok tidak boleh bernilai negatif.

### AC-05: Transaksi Berulang
- Sistem kembali meminta jumlah pembelian setelah transaksi selesai.
- Sistem dapat melayani lebih dari satu transaksi.
- Kasir dapat mengakhiri program melalui pilihan keluar.

### AC-06: Penerapan MVC
- Model, View, dan Controller dipisahkan.
- Controller menjadi penghubung Model dan View.
- Main program menginisialisasi objek dan menjalankan aplikasi.

## 11. Definition of Done

Pekerjaan dianggap selesai apabila:

1. Seluruh class dibuat sesuai rancangan MVC.
2. Setiap method berjalan sesuai tanggung jawabnya.
3. Validasi jumlah pembelian berjalan dengan benar.
4. Perhitungan pembayaran menghasilkan nilai yang tepat.
5. Pengurangan stok berjalan sesuai transaksi.
6. Transaksi berulang dapat dijalankan.
7. Program berhasil dikompilasi dan dijalankan.
8. Seluruh Acceptance Criteria terpenuhi.
9. Perubahan kode diperiksa dan di-commit menggunakan Git.

## 12. Penutup

PRD ini menjadi pedoman pengembangan Aplikasi Kasir Sederhana berdasarkan Tugas 2 Praktikum Modul 3. Pengembangan mempertahankan bahasa Java dan arsitektur MVC dengan menambahkan dokumentasi kebutuhan, alur transaksi berulang, validasi input, aturan stok, dan kriteria penerimaan. Seluruh implementasi selanjutnya harus mengikuti ruang lingkup yang telah ditentukan.