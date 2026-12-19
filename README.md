# CHARACTER MANAGER
## Java Visual – Sprint 2: CharacterManager, Analytics & Object Reference

### Identitas Mahasiswa
- **Nama:** Mutiara Fitri Salbilla Harahap
- **NIM:** [253303621258]
- **Universitas:** Universitas Prima Indonesia (UNPRI)
- **Program Studi:** Sistem Informasi
- **Mata Kuliah:** Pemrograman Berorientasi Objek (Java)
- **Tugas:** AP6 / TP5 – Character Manager Sprint #2

---

## 1. Deskripsi Proyek

Character Manager merupakan aplikasi berbasis Java yang digunakan untuk mengelola data karakter dalam sebuah sistem permainan. Aplikasi ini menerapkan konsep Object-Oriented Programming (OOP), khususnya encapsulation, object reference, method overriding, static variable, ArrayList, dan pengelolaan objek.

Pada Sprint 2, proyek dikembangkan dengan menambahkan fitur pengelolaan karakter, pencarian, penghapusan, serta analisis data karakter berdasarkan level dan tipe karakter.

## 2. Fitur Utama

### A. Character Management
1. **addCharacter()**  
   Menambahkan karakter baru ke dalam daftar karakter.
2. **findByName()**  
   Mencari karakter berdasarkan nama.
3. **removeCharacter()**  
   Menghapus karakter berdasarkan nama.
4. **getTotalCharacters()**  
   Menghitung jumlah karakter yang tersimpan.
5. **getAllCharacters()**  
   Mengembalikan seluruh karakter dalam bentuk salinan ArrayList.
6. **Duplicate Prevention**  
   Mencegah penambahan karakter dengan nama yang sudah terdaftar.

### B. Character Analytics
1. **getAverageLevel()**  
   Menghitung rata-rata level seluruh karakter. Jika daftar kosong, method mengembalikan nilai 0.
2. **findByType()**  
   Mencari karakter berdasarkan jenis karakter seperti WARRIOR, MAGE, ARCHER, dan HEALER.

### C. Original Feature: findStrongest()

Fitur original yang dikembangkan adalah `findStrongest()`, yaitu method untuk mencari karakter dengan level tertinggi di dalam daftar.

Jika terdapat lebih dari satu karakter dengan level tertinggi yang sama, method akan mengembalikan karakter pertama yang ditemukan.

Fitur ini dipilih karena membantu pengguna mengetahui karakter dengan perkembangan level paling tinggi tanpa harus memeriksa seluruh data karakter secara manual.

## 3. Struktur Proyek

```text
CharacterManager/
├── README.md
└── src/
    ├── com/
    │   └── unpri/
    │       └── charactermanager/
    │           ├── Main.java
    │           ├── model/
    │           │   ├── Character.java
    │           │   ├── CharacterType.java
    │           │   └── CharacterManager.java
    │           └── view/
    │               └── MainWindow.java
    └── screenshoots/
```

## 4. Konsep OOP yang Digunakan

- **Encapsulation:** Atribut karakter dibuat private dan diakses melalui getter serta setter.
- **Constructor:** Digunakan untuk menginisialisasi objek Character.
- **Static Variable:** `totalCharacterCreated` digunakan untuk menghitung jumlah objek karakter yang telah dibuat.
- **Method Overriding:** Method `equals()`, `hashCode()`, dan `toString()` diimplementasikan kembali.
- **Object Reference:** Variabel objek menyimpan referensi menuju objek, bukan salinan objek secara otomatis.
- **ArrayList:** Digunakan untuk menyimpan dan mengelola kumpulan karakter.
- **Defensive Copy:** `getAllCharacters()` mengembalikan ArrayList baru agar perubahan pada daftar hasil tidak memengaruhi daftar internal CharacterManager.

## 5. Pengujian Program

Pengujian dilakukan untuk memastikan seluruh fitur berjalan sesuai kebutuhan.

| No. | Pengujian | Hasil yang Diharapkan |
|---|---|---|
| 1 | Menambahkan karakter | Karakter berhasil ditambahkan |
| 2 | Menambahkan nama duplikat | Karakter ditolak |
| 3 | Mencari karakter | Data karakter ditemukan |
| 4 | Menghapus karakter | Karakter berhasil dihapus |
| 5 | Menghitung total karakter | Jumlah karakter sesuai |
| 6 | Menghitung rata-rata level | Rata-rata dihitung dengan benar |
| 7 | Mencari berdasarkan tipe | Karakter dengan tipe sesuai ditemukan |
| 8 | Mencari level tertinggi | Karakter dengan level tertinggi ditemukan |
| 9 | Menguji defensive copy | Daftar internal tidak terpengaruh perubahan pada salinan |
| 10 | Menguji daftar kosong | Rata-rata level menghasilkan 0 |

## 6. Dokumentasi Screenshot

Screenshot pengujian program akan ditampilkan pada bagian ini.

- Pengujian penambahan dan pengelolaan karakter: `[Masukkan screenshot hasil pengujian]`
- Pengujian analytics dan findStrongest: `[Masukkan screenshot hasil pengujian]`
- Pengujian object reference dan defensive copy: `[Masukkan screenshot hasil pengujian]`

## 7. Analisis Object Reference

Dokumen analisis Object Reference untuk tugas Sprint 2:

**Google Docs:** [https://docs.google.com/document/d/1ZhUZEKh7_Dy7kive_PdXMwpcFoj7UvGTjgpmzhKEovE/edit?usp=sharing]

Dokumen tersebut membahas:
1. Hubungan referensi objek antara variabel `a` dan `b`.
2. Perbedaan reference dan primitive value.
3. Penggunaan static variable.
4. Perbedaan `equals()` dan operator `==`.
5. Risiko mengembalikan ArrayList internal secara langsung.

## 8. Kesimpulan

Melalui pengembangan Character Manager Sprint 2, konsep Object-Oriented Programming dapat diterapkan dalam pengelolaan data karakter. Implementasi ArrayList memudahkan proses penambahan, pencarian, penghapusan, dan analisis karakter.

Selain itu, penggunaan equals(), hashCode(), static variable, serta defensive copy membantu meningkatkan konsistensi dan keamanan pengelolaan objek. Fitur findStrongest() juga memberikan fungsi tambahan untuk mengetahui karakter dengan level tertinggi.

---

**Repository GitHub:** https://github.com/mutiarafitri2410/CharacterManager