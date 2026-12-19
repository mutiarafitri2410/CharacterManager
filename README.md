# CHARACTER MANAGER
## Java Visual – Universitas Prima Indonesia (UNPRI)

**Nama:** Mutiara Fitri Salbilla Harahap  
**NIM:** 253303621258  
**Program Studi:** Sistem Informasi  
**Fakultas:** Sains dan Teknologi  
**Mata Kuliah:** Java Visual (SIH-6406)  
**Repository:** [CharacterManager – GitHub](https://github.com/mutiarafitri2410/CharacterManager)

---

# TP5 – Character Manager Sprint #2
## CharacterManager, Analytics & Object Reference

### 1. Deskripsi Proyek

Character Manager merupakan aplikasi Java untuk mengelola kumpulan karakter dalam sebuah sistem permainan. Pada Sprint 2, aplikasi dikembangkan dengan menerapkan konsep Object-Oriented Programming (OOP), ArrayList, encapsulation, object reference, method overriding, dan pengelolaan data karakter.

### 2. Fitur Utama

**Character Management**
- `addCharacter()` – menambahkan karakter baru.
- `findByName()` – mencari karakter berdasarkan nama.
- `removeCharacter()` – menghapus karakter berdasarkan nama.
- `getTotalCharacters()` – menghitung jumlah karakter.
- `getAllCharacters()` – mengembalikan salinan daftar karakter.
- Duplicate prevention – mencegah nama karakter yang sama.

**Character Analytics**
- `getAverageLevel()` – menghitung rata-rata level.
- `findByType()` – mencari karakter berdasarkan tipe.
- `findStrongest()` – mencari karakter dengan level tertinggi.

### 3. Konsep OOP

- Encapsulation melalui atribut private dan getter/setter.
- Constructor untuk menginisialisasi objek.
- Static variable untuk menghitung objek karakter yang dibuat.
- Method overriding melalui `equals()`, `hashCode()`, dan `toString()`.
- Object reference untuk memahami hubungan antarvariabel objek.
- Defensive copy untuk melindungi struktur ArrayList internal.

### 4. Pengujian TP5

Pengujian mencakup penambahan karakter, penolakan nama duplikat, pencarian, penghapusan, perhitungan rata-rata level, pencarian berdasarkan tipe, pencarian level tertinggi, defensive copy, dan daftar kosong.

### 5. Google Docs TP5

Dokumen analisis Object Reference:

https://docs.google.com/document/d/1ZhUZEKh7_Dy7kive_PdXMwpcFoj7UvGTjgpmzhKEovE/edit?usp=sharing

---

# TP8 – Character Manager Sprint #3
## MainWindow, Data Dinamis & Analisis MVC

**CPMK 2 · SCPMK 3**  
**Tugas:** TP8 – AP10 Belajar Praktik

### A. Implementasi MainWindow

Pada TP8, aplikasi Character Manager dikembangkan dari program console menjadi aplikasi berbasis Graphical User Interface (GUI) menggunakan Java Swing.

Class `MainWindow` berada di package `com.unpri.charactermanager.view` dan menggunakan inheritance dengan memperluas class `JFrame`.

Jendela aplikasi memiliki judul Character Manager v0.3, ukuran 500 × 450 piksel, serta posisi tampil di tengah layar. Komponen GUI disusun menggunakan JPanel, JLabel, JScrollPane, dan BoxLayout.

Data karakter ditampilkan secara dinamis menggunakan perulangan `for-each`, sehingga JLabel dibuat berdasarkan jumlah objek Character yang diterima. Dengan demikian, program tidak perlu menuliskan JLabel satu per satu secara manual.

GUI dijalankan melalui `SwingUtilities.invokeLater()` agar pembuatan dan pengelolaan komponen Swing dilakukan pada Event Dispatch Thread (EDT).

### B. Data Karakter dan Mini-Challenge

Aplikasi menggunakan lima karakter berikut:

| No. | Nama | Tipe | Level |
|---|---|---|---:|
| 1 | Arjuna | WARRIOR | 5 |
| 2 | Merlin | MAGE | 3 |
| 3 | Athena | ARCHER | 4 |
| 4 | Hercules | WARRIOR | 8 |
| 5 | Luna | HEALER | 6 |

**Alasan pemilihan karakter tambahan:**

1. **Hercules – WARRIOR, Level 8.** Dipilih sebagai karakter petarung yang memiliki kemampuan fisik kuat. Level 8 digunakan untuk menunjukkan karakter dengan tingkat kemampuan yang tinggi.
2. **Luna – HEALER, Level 6.** Dipilih sebagai karakter pendukung yang memiliki peran membantu pemulihan karakter lain. Level 6 menggambarkan kemampuan pendukung yang sudah berkembang.

**Mini-Challenge: Rata-rata Level**

Program menghitung rata-rata level dengan menjumlahkan seluruh level karakter kemudian membaginya dengan jumlah karakter.

Rumus:

Rata-rata Level = Total Level / Jumlah Karakter

Perhitungan:

(5 + 3 + 4 + 8 + 6) / 5 = 5,20

Hasil yang ditampilkan pada JLabel adalah **Rata-rata Level: 5,20**.

Jika daftar karakter kosong, program mengembalikan nilai 0,0 sehingga tidak terjadi pembagian dengan nol.

### C. Struktur Aliran Data dan MVC

Aliran data aplikasi dimulai dari `Main.java` yang membuat objek `CharacterManager` dan menambahkan data karakter. `CharacterManager` berperan sebagai Model karena menyimpan dan mengelola kumpulan objek Character menggunakan ArrayList. Selanjutnya, Main mengambil data melalui method `getAllCharacters()` dan mengirimkan daftar tersebut ke constructor `MainWindow`. MainWindow berperan sebagai View yang menampilkan data karakter menggunakan JLabel.

Dalam konsep Model-View-Controller (MVC), Model bertanggung jawab terhadap data dan logika pengelolaan karakter, sedangkan View bertanggung jawab terhadap tampilan antarmuka. Controller bertugas menangani interaksi pengguna serta mengatur komunikasi antara Model dan View. Pada implementasi TP8 ini, Main.java masih menjadi pengatur awal yang menghubungkan Model dan View. Pemisahan Controller secara khusus dapat dikembangkan pada tahap selanjutnya agar struktur aplikasi semakin sesuai dengan prinsip MVC.

### D. Screenshot Hasil Program

**1. Screenshot sebelum perubahan data**

![Character Manager sebelum perubahan data](src/screenshoots/tp8before.png)

**2. Screenshot sesudah perubahan data**

![Character Manager sesudah perubahan data](src/screenshoots/tp8after.png)

Kedua screenshot digunakan sebagai bukti tampilan aplikasi dan perubahan data karakter beserta statistik rata-rata level.

### E. Google Docs – Analisis GUI dan MVC

Dokumen analisis TP8 membahas lima materi utama:

1. Perbedaan program sekuensial dan event-driven programming.
2. Fungsi `SwingUtilities.invokeLater()` dan Event Dispatch Thread.
3. Identifikasi kesalahan dan perbaikan kode JFrame.
4. Perbedaan relasi inheritance (is-a) dan composition/aggregation (has-a).
5. Pembagian tanggung jawab Model, View, dan Controller.

**Link Google Docs TP8:**

[https://docs.google.com/document/d/1ZhUZEKh7_Dy7kive_PdXMwpcFoj7UvGTjgpmzhKEovE/edit?usp=sharing]

### F. Kesimpulan TP8

Melalui TP8, aplikasi Character Manager berhasil dikembangkan dari program berbasis console menjadi aplikasi GUI menggunakan Java Swing. Data karakter ditampilkan secara dinamis melalui perulangan, sementara statistik rata-rata level dihitung berdasarkan data yang tersedia. Implementasi ini memperkenalkan konsep event-driven programming, Event Dispatch Thread, inheritance, serta pemisahan tanggung jawab Model dan View dalam arsitektur MVC.

---

## Kesimpulan Proyek

Pengembangan Character Manager dari Sprint 2 hingga Sprint 3 memberikan pengalaman dalam menerapkan konsep OOP, pengelolaan data menggunakan ArrayList, object reference, dan pembuatan GUI dengan Java Swing. Proyek ini juga menjadi latihan untuk memahami aliran data serta pentingnya pemisahan tanggung jawab dalam pengembangan aplikasi.

**Repository GitHub:**  
https://github.com/mutiarafitri2410/CharacterManager