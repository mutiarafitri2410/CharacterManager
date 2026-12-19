# CHARACTER MANAGER
## Java Visual – Universitas Prima Indonesia

**Nama:** Mutiara Fitri Salbilla Harahap  
**NIM:** 253303621258 **  
**Program Studi:** Sistem Informasi  
**Mata Kuliah:** Java Visual (SIH-6406)  
**Dosen:** Dr. Evta Indra  

**Repository:** https://github.com/mutiarafitri2410/CharacterManager  
**Branch:** `sprint-4`

---

# 1. Deskripsi Project

Character Manager merupakan aplikasi berbasis Java yang dikembangkan untuk mempelajari konsep Object-Oriented Programming (OOP), pengelolaan objek, serta pembuatan antarmuka menggunakan Java Swing.

Pengembangan proyek dilakukan secara bertahap melalui beberapa sprint. Setiap sprint menambahkan fitur dan konsep pemrograman yang berbeda, mulai dari pengelolaan objek Character, ArrayList, object reference, defensive copy, hingga pengaturan tema dan properti komponen antarmuka.

---

# 2. Sprint 2 – TP5 / AP6
## Object Reference dan Analisis Karakter

Sprint ini berfokus pada pengelolaan objek Character menggunakan ArrayList dan konsep encapsulation.

### Fitur yang diimplementasikan

- `equals()` untuk membandingkan karakter berdasarkan nama.
- `addCharacter()` untuk menambahkan karakter.
- `findByName()` untuk mencari karakter.
- `removeCharacter()` untuk menghapus karakter.
- `getTotalCharacters()` untuk menghitung jumlah karakter.
- `getAllCharacters()` untuk mengembalikan defensive copy.
- Penolakan nama karakter duplikat.
- `getAverageLevel()` untuk menghitung rata-rata level.
- `findByType()` untuk mencari karakter berdasarkan role.
- `findStrongest()` untuk mencari karakter dengan level tertinggi.

### Konsep yang dipelajari

Object reference merupakan referensi yang menunjuk ke objek di memori. Ketika dua variabel menunjuk objek yang sama, perubahan melalui salah satu variabel dapat terlihat melalui variabel lainnya.

Defensive copy digunakan untuk melindungi struktur koleksi internal agar perubahan pada salinan ArrayList tidak mengubah koleksi asli.

---

# 3. Sprint 4 – TP10 / AP13
## Theming, Properti Komponen, dan Analisis MVC

### 3.1 Deskripsi TP10

Pada Sprint 4, aplikasi Character Manager dikembangkan dengan memperhatikan konsistensi tampilan antarmuka menggunakan Java Swing.

Pengaturan warna, font, dan border dipisahkan ke dalam kelas `AppTheme.java`. Sementara itu, `MainWindow.java` bertanggung jawab menampilkan informasi karakter menggunakan komponen Swing.

Pengembangan ini menerapkan konsep pemisahan tanggung jawab antara Model dan View serta penggunaan properti komponen untuk menghasilkan tampilan yang lebih terstruktur.

### 3.2 Implementasi AppTheme

Kelas `AppTheme.java` berada pada package:

`com.unpri.charactermanager.view`

AppTheme digunakan sebagai pusat pengaturan tema aplikasi.

Komponen yang disediakan meliputi:

- Tujuh konfigurasi warna aplikasi.
- Empat konfigurasi font.
- Border utama dan border khusus berdasarkan role.
- Method `colorFor()` untuk menentukan warna kartu berdasarkan role karakter.
- Method `borderFor()` untuk menentukan border berdasarkan role karakter.

Penggunaan AppTheme membuat pengaturan tampilan lebih konsisten dan menghindari penulisan warna serta font secara berulang di MainWindow.

### 3.3 Implementasi MainWindow

`MainWindow.java` berfungsi sebagai bagian View yang menampilkan data karakter dalam bentuk kartu.

Informasi yang ditampilkan meliputi:

- Nama karakter.
- Role atau tipe karakter.
- Level karakter.
- Informasi tambahan melalui tooltip.

Warna kartu diperoleh melalui `AppTheme.colorFor()`, sedangkan border ditentukan menggunakan `AppTheme.borderFor()`.

Setiap kartu menggunakan `setOpaque(true)` agar warna latar belakang JPanel dapat ditampilkan dengan benar.

Jendela menggunakan `pack()` agar ukuran JFrame menyesuaikan preferred size komponen di dalamnya.

### 3.4 Mini Challenge: High Level Character

Karakter dengan level minimal 5 mendapatkan penekanan visual berupa warna emas dan font tebal.

Batas level disimpan dalam konstanta bernama `HIGH_LEVEL_THRESHOLD`.

Penggunaan konstanta membuat kode lebih mudah dibaca dan memudahkan perubahan batas level apabila dibutuhkan.

### 3.5 Properti Tambahan Komponen

**a. Tooltip**

Method `setToolTipText()` digunakan untuk menampilkan informasi karakter ketika pointer diarahkan ke kartu.

Informasi tersebut mencakup nama, role, dan level karakter. Tooltip membantu pengguna memperoleh detail tanpa memenuhi tampilan utama dengan terlalu banyak teks.

**b. Enabled State**

Method `setEnabled()` digunakan untuk memberikan perbedaan status visual pada kartu karakter.

Karakter dengan level 1 dibuat nonaktif sebagai penanda bahwa karakter tersebut masih berada pada level awal.

**c. Border berdasarkan Role**

Setiap kartu menggunakan border sesuai role karakter. Hal ini membantu membedakan karakter Warrior, Mage, Archer, dan Healer secara visual.

### 3.6 Analisis MVC

Pemetaan warna role diletakkan pada AppTheme karena warna merupakan bagian dari presentasi antarmuka atau View, bukan data utama karakter.

Kelas Character sebagai Model bertanggung jawab menyimpan data seperti nama, role, dan level. Jika warna disimpan langsung pada Character, Model akan bergantung pada detail tampilan.

Pemisahan ini membuat perubahan desain dapat dilakukan pada AppTheme tanpa mengubah struktur Model. Selain itu, kelas Character dapat digunakan kembali pada antarmuka lain tanpa harus bergantung pada Java Swing.

### 3.7 Screenshot Hasil TP10

**Tampilan setelah pengembangan TP10:**

![Screenshot hasil Character Manager TP10](src/screenshoots/tp10output.png)

**Tampilan sebelum pengembangan TP10:**

Tambahkan screenshot versi sebelumnya ke folder `src/screenshoots/` dengan nama `tp10-before.png`, kemudian tampilkan menggunakan:

`![Screenshot sebelum TP10](src/screenshoots/tp10-before.png)`

Screenshot sebelum dan sesudah digunakan untuk menunjukkan perubahan tampilan aplikasi selama pengembangan.

### 3.8 Google Docs – Analisis TP10

Dokumen analisis TP10 berisi pembahasan mengenai:

1. JavaBeans, getter, dan setter.
2. Penggunaan `setOpaque(true)` pada komponen Swing.
3. Perbedaan `setSize()`, `setPreferredSize()`, dan `pack()`.
4. Pemisahan tanggung jawab Model dan View.
5. Penggunaan logical font dan `deriveFont()`.

**Link Google Docs TP10:**

https://docs.google.com/document/d/1qX2ILElsqasPSKY6klvQ_IdoGmBe6Y85oEK9Ih5CQ2E/edit?usp=sharing

---

# 4. Struktur Project

Struktur utama proyek Character Manager:

```text
CharacterManager/
│
├── README.md
│
└── src/
    ├── com/
    │   └── unpri/
    │       └── charactermanager/
    │           ├── CharacterManager.java
    │           ├── Main.java
    │           ├── model/
    │           │   ├── Character.java
    │           │   └── CharacterType.java
    │           └── view/
    │               ├── AppTheme.java
    │               └── MainWindow.java
    │
    └── screenshoots/
        ├── tp3output.png
        ├── tp5output.png
        ├── tp10output.png
        └── tp10-before.png
```

---

# 5. Kesimpulan

Melalui pengembangan Character Manager, saya mempelajari pentingnya pemisahan tanggung jawab antara Model dan View dalam aplikasi Java.

Penggunaan AppTheme membantu menjaga konsistensi warna, font, dan border. Sementara itu, MainWindow mengatur tampilan informasi karakter menggunakan komponen Java Swing.

Penerapan `setOpaque(true)`, tooltip, enabled state, konstanta batas level, serta `pack()` membuat antarmuka lebih terstruktur dan mudah dipelihara.

Pengembangan dilakukan secara bertahap melalui beberapa sprint dengan commit yang menunjukkan proses penambahan fitur dan perbaikan dokumentasi.