# CHARACTER MANAGER – SPRINT #6
## TP14 / AP19 – Form Input, Validasi & Analisis MVC

**Nama:** Mutiara Fitri Salbilla Harahap  
**NIM:** 253303621258  
**Program Studi:** Sistem Informasi  
**Mata Kuliah:** Java Visual (SIH-6406)  
**Universitas:** Universitas Prima Indonesia  
**Dosen:** Dr. Evta Indra  

**Repository:** https://github.com/mutiarafitri2410/CharacterManager  
**Branch:** `sprint-6`

---

## 1. Deskripsi Tugas

Pada TP14, aplikasi Character Manager dikembangkan dengan menambahkan form input karakter menggunakan Java Swing. Form digunakan untuk memasukkan nama, memilih role, dan menentukan level karakter.

Pengembangan ini berfokus pada validasi input, perlindungan aturan bisnis pada Model, serta pemisahan tanggung jawab antara View dan Model. Pengguna mendapatkan pesan kesalahan secara langsung apabila memasukkan data yang tidak sesuai.

## 2. Implementasi CharacterFormPanel

Kelas `CharacterFormPanel` berada pada package:

`com.unpri.charactermanager.view`

Form menggunakan tiga komponen utama:

1. `JTextField` untuk memasukkan nama karakter.
2. `JComboBox<CharacterType>` untuk memilih role karakter.
3. `JSpinner` dengan `SpinnerNumberModel(1, 1, 99, 1)` untuk menentukan level dari 1 sampai 99.

Input nama dibersihkan menggunakan `trim()` sebelum divalidasi. Nilai spinner dibaca setelah pemanggilan `commitEdit()` agar nilai yang sedang diketik diproses terlebih dahulu.

## 3. Validasi Input Nama

Validasi nama dilakukan melalui method `validateName()` dengan urutan sebagai berikut:

1. **Kelengkapan:** nama tidak boleh kosong.
2. **Panjang:** nama maksimal 30 karakter.
3. **Format:** nama tidak boleh mengandung spasi ganda.
4. **Keunikan:** nama tidak boleh sama dengan nama karakter yang sudah tersimpan.

Method `validateName()` hanya mengembalikan pesan kesalahan atau `null`. Method tersebut tidak mengubah komponen antarmuka.

Ketika terjadi kesalahan, aplikasi menampilkan pesan inline, mengubah border kolom nama menjadi merah, dan mengembalikan fokus ke kolom nama. Border asli disimpan agar dapat dipulihkan ketika validasi berikutnya dilakukan.

## 4. Validasi pada Model

Model tetap melakukan validasi meskipun input berasal dari luar form.

### 4.1 Validasi kelas Character

Konstruktor dan setter `Character` memeriksa:

- Nama tidak boleh kosong.
- Nama maksimal 30 karakter.
- Role tidak boleh `null`.
- Level harus berada pada rentang 1 sampai 99.
- Karakter dengan role `MAGE` tidak boleh memiliki level di atas 60.

Apabila aturan dilanggar, Model melempar `IllegalArgumentException` dengan pesan yang menjelaskan kesalahan.

### 4.2 Validasi CharacterManager

Kelas `CharacterManager` menyediakan method `isNameTaken()` untuk memeriksa nama yang sudah digunakan.

Model juga menerapkan batas maksimal 20 karakter. Aturan ini menjaga jumlah data tetap sesuai ketentuan, termasuk jika data ditambahkan melalui sumber lain selain form.

## 5. Dua Aturan Validasi Tambahan

### 5.1 View – Larangan spasi ganda

Nama yang mengandung dua atau lebih spasi berturut-turut ditolak melalui `validateName()`.

Aturan ini ditempatkan pada View karena berkaitan dengan format pengetikan dan umpan balik langsung kepada pengguna. Pengguna dapat segera memperbaiki nama sebelum objek Character dibuat.

### 5.2 Model – Maksimal 20 karakter

Jumlah karakter dalam `CharacterManager` dibatasi maksimal 20.

Aturan ini ditempatkan pada Model karena merupakan aturan pengelolaan data, bukan sekadar aturan tampilan. Pembatasan tetap berlaku ketika data ditambahkan dari sumber lain, misalnya file JSON.

## 6. Tabel Pengujian

Hasil nyata berikut harus dicocokkan dengan pengujian langsung pada aplikasi. Jangan mengisi hasil berdasarkan perkiraan; catat pesan dan perilaku yang benar-benar muncul.

| No. | Input / Skenario | Hasil Diharapkan | Hasil Nyata | Lapisan yang Menangkap |
|---|---|---|---|---|
| 1 | Nama kosong | Ditolak, muncul pesan nama wajib diisi | Isi setelah pengujian | View |
| 2 | Nama yang sudah terdaftar | Ditolak, muncul pesan nama sudah digunakan | Isi setelah pengujian | View |
| 3 | Nama dengan spasi di awal/akhir | Spasi dibersihkan dengan trim(), nama valid dapat diproses | Isi setelah pengujian | View |
| 4 | Nama dengan spasi ganda | Ditolak dengan pesan format nama | Isi setelah pengujian | View |
| 5 | Nama lebih dari 30 karakter | Ditolak | Isi setelah pengujian | View dan Model |
| 6 | Role MAGE dengan level 61 | Ditolak dengan pesan batas level MAGE | Isi setelah pengujian | Model |
| 7 | Role MAGE dengan level 60 | Diterima jika data lain valid | Isi setelah pengujian | Model |
| 8 | Level di luar rentang 1–99 | Ditolak | Isi setelah pengujian | View dan Model |
| 9 | Nama baru dan data valid | Karakter berhasil ditambahkan dan tampil pada daftar | Isi setelah pengujian | View dan Model |
| 10 | Menambahkan karakter ke-21 | Ditolak karena jumlah maksimal 20 | Isi setelah pengujian | Model |

### Catatan evaluasi pengujian

Setiap hasil nyata dibandingkan dengan hasil yang diharapkan. Apabila hasil berbeda, pemeriksaan dilakukan pada urutan validasi, pengolahan input, dan aturan pada Model.

Sebagai contoh, jika nama dengan spasi di awal atau akhir tidak dibersihkan, pemeriksaan `trim()` perlu dipastikan dilakukan sebelum `validateName()`. Jika MAGE level 61 diterima, pemeriksaan `validateLevelForRole()` pada Model perlu diperiksa kembali.

## 7. Screenshot Pengujian TP14

Screenshot berikut menjadi bukti tiga kondisi utama form: input kosong, nama duplikat, dan penambahan karakter yang berhasil.

### 7.1 Validasi nama kosong

![Error nama kosong](src/screenshoots/tp14-empty.png)

**Keterangan:** Pengguna menekan tombol tambah tanpa mengisi nama. Aplikasi menampilkan pesan bahwa nama karakter wajib diisi dan memberi penanda pada kolom nama.

### 7.2 Validasi nama duplikat

![Error nama duplikat](src/screenshoots/tp14-duplicate.png)

**Keterangan:** Pengguna memasukkan nama karakter yang sudah terdaftar. Aplikasi menolak input dan menampilkan pesan bahwa nama karakter sudah digunakan.

### 7.3 Berhasil menambahkan karakter

![Berhasil menambahkan karakter](src/screenshoots/tp14-success.png)

**Keterangan:** Setelah seluruh input valid, karakter berhasil dibuat, disimpan melalui CharacterManager, dan langsung muncul pada daftar karakter melalui `refreshList()`.

## 8. Kompromi Sementara pada Sprint #6

Pada Sprint #6, tombol tambah masih menggunakan `ActionListener` sederhana untuk menangani aksi pengguna. Pendekatan ini dipilih agar alur input dan validasi dapat dipahami terlebih dahulu sebelum menggunakan pola pengelolaan event yang lebih terstruktur.

Selain itu, `CharacterFormPanel` masih memanggil `CharacterManager` secara langsung untuk menambahkan karakter dan memeriksa keunikan nama. Hal ini membuat View masih mengetahui Model secara langsung. Pada pengembangan berikutnya, tanggung jawab tersebut diharapkan dipindahkan ke Controller agar View hanya mengelola interaksi pengguna, sedangkan Controller mengatur komunikasi antara View dan Model.

## 9. Google Docs – Analisis Input dan Validasi

Dokumen analisis TP14 membahas lima topik utama:

1. Pemilihan komponen input berdasarkan ruang nilai yang sah.
2. Perbedaan validasi format dan validasi makna.
3. Pentingnya validasi dua lapis pada View dan Model.
4. Prinsip umpan balik kesalahan yang terlihat, spesifik, dekat dengan sumber, dan mengarahkan.
5. Penggunaan casting, `ClassCastException`, serta kompromi sementara pada Sprint #6.

**Link Google Docs TP14:**

https://docs.google.com/document/d/1MAS-c4WzmJTEnDowe03OGFjgCdyr-c7wJHsZWs2JUVs/edit?usp=sharing
---

## 10. Kesimpulan

Melalui TP14, saya mempelajari bahwa validasi input harus dilakukan pada lapisan yang tepat. View bertugas memberikan pengalaman input dan umpan balik kepada pengguna, sedangkan Model menjaga aturan bisnis agar data tetap valid dari berbagai sumber.

Penggunaan JTextField, JComboBox, dan JSpinner membantu membatasi jenis input yang dapat dimasukkan. Validasi berlapis, exception, serta pembaruan daftar melalui `refreshList()` membuat aplikasi Character Manager lebih terstruktur dan dapat dikembangkan lebih lanjut menggunakan pola MVC.