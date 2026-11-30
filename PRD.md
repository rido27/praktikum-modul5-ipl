
# Product Requirements Document (PRD): Cinema Booking System

## 1. Core User Flows

1. Pengguna memilih kategori tiket bioskop, yaitu Standard, Deluxe, Premium, atau Mahasiswa.
2. Pengguna memasukkan nama film, harga tiket, dan jumlah tiket yang ingin dipesan.
3. Sistem memvalidasi harga tiket dan jumlah tiket. Harga dan jumlah tiket tidak boleh bernilai nol atau negatif.
4. Sistem menghitung subtotal pembayaran berdasarkan harga tiket dikalikan jumlah tiket.
5. Sistem menghitung biaya administrasi secara otomatis sesuai kategori bioskop:
   - StandardCinema: 10% dari harga tiket.
   - DeluxeCinema: 12% dari harga tiket.
   - PremiumCinema: 20% dari harga tiket.
   - MahasiswaCinema: 5% dari harga tiket.
6. Sistem menghitung total pembayaran dari subtotal ditambah biaya administrasi.
7. Sistem menyimpan riwayat pesanan (Order).
8. Sistem menampilkan ringkasan pembayaran kepada pengguna.

## 2. Data Model & Schema

### Entity Cinema (Abstract)
- id: String
- name: String
- price: Double

### Entity Order
- orderId: String
- cinema: Cinema
- quantity: int
- totalPay: Double
- createdAt: Date

### Relasi
- Satu objek Cinema dapat digunakan dalam beberapa pesanan.
- Setiap Order memiliki satu kategori Cinema.
- Setiap Order menyimpan informasi jumlah tiket dan total pembayaran.

## 3. Tech Stack & Constraints

### Tech Stack
- Bahasa Pemrograman: Java (JDK 17+)
- Arsitektur: MVC (Model-View-Controller)
- Version Control: Git dan GitHub
- IDE: Visual Studio Code

### Constraints (Batasan Sistem)
- Dilarang menggunakan percabangan instanceof untuk menghitung biaya administrasi.
- Perhitungan biaya administrasi wajib menerapkan Polymorphism dan Open/Closed Principle (OCP).
- Dilarang menggabungkan logika tampilan (print/output) di dalam class Model Order.
- Setiap class hanya memiliki satu tanggung jawab sesuai Single Responsibility Principle (SRP).
- Input harga tiket dan jumlah tiket harus divalidasi menggunakan Defensive Programming.
- Penamaan variabel dan method harus mengikuti aturan Clean Code.

## 4. Acceptance Criteria

1. Sistem dapat menerima empat kategori bioskop: Standard, Deluxe, Premium, dan Mahasiswa.
2. Setiap kategori memiliki persentase biaya administrasi sesuai ketentuan.
3. Sistem dapat menghitung subtotal dan total pembayaran dengan benar.
4. Input harga tiket kurang dari atau sama dengan nol harus ditolak.
5. Input jumlah tiket kurang dari atau sama dengan nol harus ditolak.
6. Penambahan jenis bioskop baru tidak mengharuskan perubahan pada kode perhitungan yang sudah ada.
7. Sistem dapat menyimpan dan menampilkan riwayat pemesanan.
8. Program menerapkan arsitektur MVC, prinsip SOLID, dan Clean Code.
