
# Project Context & Engineering Rules (CLAUDE.md)

## 1. Prinsip Desain (S.O.L.I.D.)

- SRP (Single Responsibility Principle):
  Satu class hanya memiliki satu tanggung jawab.
  Pisahkan logika bisnis, tampilan (View), dan persistensi.

- OCP (Open/Closed Principle):
  Gunakan abstract class atau interface untuk perilaku yang bervariasi.
  Hindari if-else bertingkat dengan instanceof.

- LSP (Liskov Substitution Principle):
  Subclass harus dapat menggantikan superclass tanpa merusak kontrak.

- ISP (Interface Segregation Principle):
  Buat interface yang spesifik dan ramping sesuai kebutuhan.

- DIP (Dependency Inversion Principle):
  High-level module harus bergantung pada abstraksi (interface),
  bukan pada class konkret.

## 2. Pola Arsitektur (MVC)

Pisahkan kode ke dalam tiga komponen utama:

- Model:
  Bertanggung jawab terhadap data dan aturan domain aplikasi.

- View:
  Bertanggung jawab terhadap tampilan konsol atau antarmuka pengguna (UI).

- Controller:
  Bertanggung jawab mengatur aliran data antara Model dan View.

## 3. Disiplin Clean Code & Defensive Programming

- Naming:
  Gunakan kata benda untuk nama variabel dan class,
  serta kata kerja untuk nama method.
  Gunakan camelCase/PascalCase secara konsisten.

- Function:
  Maksimal 10–15 baris per method dan hanya melakukan satu hal.

- Comments:
  Hindari noise comments dan journal comments.
  Gunakan komentar hanya jika diperlukan untuk menjelaskan logika.

- Defensive Programming & Security:
  Validasi seluruh input parameter menggunakan guard clauses
  atau exceptions.

  Jangan pernah menaruh kredensial atau API key secara hardcoded
  di dalam kode sumber.

## 4. Alur Kerja Agen AI

- Selalu baca PRD.md dan todo.md sebelum menulis kode.
- Gunakan siklus Explore -> Plan -> Implement -> Verify
  untuk satu task pada satu waktu.
- Jangan mengerjakan beberapa task sekaligus.
- Periksa perubahan kode sebelum melakukan commit.
- Pastikan implementasi sesuai dengan Acceptance Criteria
  yang terdapat di PRD.md.
