# Project Context & Engineering Rules

## 1. Project Overview
Project ini merupakan aplikasi Kasir sederhana berbasis Java Console dengan arsitektur Model-View-Controller (MVC).

Aplikasi digunakan untuk menampilkan informasi barang, menerima jumlah pembelian, menghitung total pembayaran, dan memperbarui stok barang.

## 2. Technology Stack
- Bahasa pemrograman: Java
- Versi: Java 17 atau lebih baru
- IDE: Visual Studio Code
- Input: Scanner
- Penyimpanan: Memori program (tanpa database)
- Version Control: Git dan GitHub

## 3. Arsitektur MVC

Pisahkan tanggung jawab program menjadi beberapa class:

- Barang.java: Model untuk menyimpan nama barang, harga, dan stok.
- BarangView.java: View untuk menampilkan informasi barang, total pembayaran, dan pesan.
- BarangController.java: Controller untuk mengatur proses transaksi dan validasi.
- Kasir.java: Main program untuk menjalankan aplikasi.

## 4. Prinsip S.O.L.I.D.

- SRP (Single Responsibility Principle): Setiap class hanya memiliki satu tanggung jawab.
- OCP (Open/Closed Principle): Program mudah dikembangkan tanpa mengubah bagian yang tidak berkaitan.
- LSP (Liskov Substitution Principle): Jika menggunakan pewarisan, subclass harus dapat menggantikan superclass tanpa merusak perilaku.
- ISP (Interface Segregation Principle): Hindari interface yang memiliki terlalu banyak tanggung jawab.
- DIP (Dependency Inversion Principle): Pisahkan ketergantungan antarbagian program.

## 5. Clean Code
- Gunakan nama class dan method yang jelas.
- Gunakan PascalCase untuk nama class dan camelCase untuk method serta variabel.
- Setiap method harus memiliki satu tanggung jawab.
- Hindari kode duplikat.
- Gunakan komentar hanya jika diperlukan.
- Lakukan validasi terhadap input pengguna.

## 6. Aturan Bisnis
- Nama barang: GeForce GTX 1060Ti.
- Harga barang: Rp3.000.
- Stok awal: 10 unit.
- Jumlah pembelian harus lebih besar dari 0.
- Jumlah pembelian tidak boleh melebihi stok.
- Jika stok tidak mencukupi, transaksi ditolak dan stok tidak berubah.
- Total pembayaran dihitung dari jumlah pembelian dikalikan harga barang.
- Setelah transaksi berhasil, stok harus berkurang.
- Transaksi dapat dilakukan berulang kali sampai kasir memilih keluar.
- Input yang bukan angka harus ditangani dengan pesan kesalahan dan meminta input ulang.

## 7. Aturan Pengembangan
- Selalu baca PRD.md dan todo.md sebelum mengubah kode.
- Kerjakan satu task dalam satu waktu.
- Gunakan siklus Explore, Plan, Implement, Verify, dan Commit.
- Jangan mengubah fitur yang tidak berkaitan dengan task.
- Periksa perubahan kode sebelum melakukan commit.
- Pastikan program dapat dikompilasi dan dijalankan setelah perubahan.

## 8. Larangan
- Jangan menambahkan database.
- Jangan menambahkan sistem login.
- Jangan menambahkan pembayaran online.
- Jangan menambahkan fitur yang tidak tercantum dalam PRD.md.
- Jangan menggabungkan logika Model, View, dan Controller ke dalam satu class.