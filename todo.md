# RENCANA EKSEKUSI BERTAHAP (todo.md)
# APLIKASI KASIR SEDERHANA

## Task 1: Implementasi Model Barang
- [ ] Membuat class Barang.
- [ ] Membuat atribut nama, harga, dan stok.
- [ ] Membuat constructor Barang.
- [ ] Membuat getter dan setter.
- [ ] Membuat method hitungPembayaran(int qty).
- [ ] Membuat method kurangiStok(int qty).
- [ ] Menambahkan validasi harga dan stok.
- [ ] Memastikan stok tidak dapat bernilai negatif.
- [ ] Melakukan pengujian class Barang.

## Task 2: Implementasi View Barang
- [ ] Membuat class BarangView.
- [ ] Membuat method tampilkanBarang().
- [ ] Membuat method tampilkanPembayaran().
- [ ] Membuat method tampilkanPesan().
- [ ] Menampilkan nama, harga, dan stok barang.
- [ ] Menampilkan total pembayaran.
- [ ] Menampilkan pesan transaksi berhasil atau gagal.
- [ ] Melakukan pengujian tampilan informasi barang.

## Task 3: Implementasi Controller Transaksi
- [ ] Membuat class BarangController.
- [ ] Menghubungkan Barang sebagai Model.
- [ ] Menghubungkan BarangView sebagai View.
- [ ] Membuat constructor BarangController.
- [ ] Membuat method updateView().
- [ ] Membuat method transaksiPembelian().
- [ ] Menambahkan validasi jumlah pembelian.
- [ ] Menolak jumlah pembelian nol dan negatif.
- [ ] Memeriksa ketersediaan stok.
- [ ] Menolak transaksi jika stok tidak mencukupi.
- [ ] Menghitung total pembayaran.
- [ ] Mengurangi stok setelah transaksi berhasil.
- [ ] Memastikan stok tidak berubah jika transaksi gagal.
- [ ] Melakukan pengujian proses transaksi.

## Task 4: Implementasi Main Program dan Transaksi Berulang
- [ ] Membuat class Kasir sebagai program utama.
- [ ] Membuat objek Barang.
- [ ] Membuat objek BarangView.
- [ ] Membuat objek BarangController.
- [ ] Mengimplementasikan input menggunakan Scanner.
- [ ] Menghubungkan seluruh komponen MVC.
- [ ] Membuat perulangan transaksi.
- [ ] Menambahkan pilihan untuk mengakhiri program.
- [ ] Menambahkan penanganan input bukan angka.
- [ ] Memastikan program meminta input ulang jika terjadi kesalahan.
- [ ] Menguji transaksi lebih dari satu kali.
- [ ] Melakukan pengujian keseluruhan alur aplikasi.

## Task 5: Verifikasi dan Dokumentasi
- [ ] Memeriksa struktur seluruh class.
- [ ] Memeriksa penerapan arsitektur MVC.
- [ ] Memeriksa pemisahan tanggung jawab setiap class.
- [ ] Mengompilasi seluruh program Java.
- [ ] Menguji transaksi dengan jumlah valid.
- [ ] Menguji pembelian dengan jumlah nol.
- [ ] Menguji pembelian dengan jumlah negatif.
- [ ] Menguji input bukan angka.
- [ ] Menguji pembelian melebihi stok.
- [ ] Memastikan stok tidak berubah jika transaksi gagal.
- [ ] Memastikan transaksi berulang berjalan.
- [ ] Memastikan seluruh Acceptance Criteria terpenuhi.
- [ ] Memperbarui README.md.
- [ ] Memeriksa perubahan menggunakan Git diff.
- [ ] Melakukan commit dan push ke GitHub.