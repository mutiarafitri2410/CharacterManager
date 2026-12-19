
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       CHARACTER MANAGER AP6");
        System.out.println("====================================");

        CharacterManager manager = new CharacterManager();

        // =====================================
        // BAGIAN A: CHARACTER MANAGEMENT
        // =====================================

        System.out.println("\n===== BAGIAN A: CHARACTER MANAGEMENT =====");

        // 1. Menambahkan karakter
        System.out.println("\n--- Menambahkan Karakter ---");

        manager.addCharacter(
            new Character("Arjuna", CharacterType.WARRIOR, 5)
        );

        manager.addCharacter(
            new Character("Merlin", CharacterType.MAGE, 3)
        );

        manager.addCharacter(
            new Character("Athena", CharacterType.ARCHER, 4)
        );

        manager.addCharacter(
            new Character("Hercules", CharacterType.WARRIOR, 8)
        );

        manager.addCharacter(
            new Character("Luna", CharacterType.HEALER, 6)
        );

        for (Character character : manager.getAllCharacters()) {
            System.out.println(character);
        }

        // 2. Menguji nama duplikat
        System.out.println("\n--- Menguji Nama Duplikat ---");

        boolean duplicate = manager.addCharacter(
            new Character("Arjuna", CharacterType.MAGE, 10)
        );

        System.out.println("Berhasil menambahkan duplikat: " + duplicate);

        // 3. Mencari karakter berdasarkan nama
        System.out.println("\n--- Mencari Karakter ---");

        Character found = manager.findByName("Merlin");

        if (found != null) {
            System.out.println("Karakter ditemukan: " + found);
        } else {
            System.out.println("Karakter tidak ditemukan.");
        }

        // 4. Menghitung total karakter
        System.out.println("\n--- Total Karakter ---");

        System.out.println(
            "Total karakter: " + manager.getTotalCharacters()
        );

        // 5. Menghapus karakter
        System.out.println("\n--- Menghapus Karakter ---");

        boolean removed = manager.removeCharacter("Athena");

        System.out.println("Athena berhasil dihapus: " + removed);

        System.out.println(
            "Total setelah penghapusan: " + manager.getTotalCharacters()
        );

        // =====================================
        // BAGIAN B: MINI CHALLENGE
        // =====================================

        System.out.println("\n===== BAGIAN B: MINI CHALLENGE =====");

        // 1. Menghitung rata-rata level
        System.out.println("\n--- Average Level ---");

        System.out.println(
            "Rata-rata level: " + manager.getAverageLevel()
        );

        // 2. Mencari karakter berdasarkan tipe
        System.out.println("\n--- Find By Type: WARRIOR ---");

        ArrayList<Character> warriors =
            manager.findByType(CharacterType.WARRIOR);

        for (Character character : warriors) {
            System.out.println(character);
        }

        // =====================================
        // BAGIAN C: ORIGINAL FEATURE
        // =====================================

        System.out.println("\n===== BAGIAN C: FIND STRONGEST =====");

        Character strongest = manager.findStrongest();

        if (strongest != null) {
            System.out.println("Karakter dengan level tertinggi:");
            System.out.println(strongest);
        } else {
            System.out.println("Belum ada karakter.");
        }

        // =====================================
        // PENGUJIAN DEFENSIVE COPY
        // =====================================

        System.out.println("\n===== DEFENSIVE COPY TEST =====");

        System.out.println(
            "Total data asli sebelum perubahan: "
            + manager.getTotalCharacters()
        );

        ArrayList<Character> copiedList = manager.getAllCharacters();

        // Mengubah daftar salinan
        copiedList.clear();

        System.out.println(
            "Jumlah data salinan setelah clear: "
            + copiedList.size()
        );

        System.out.println(
            "Total data asli setelah salinan di-clear: "
            + manager.getTotalCharacters()
        );

        // =====================================
        // PENGUJIAN EMPTY LIST
        // =====================================

        System.out.println("\n===== EMPTY LIST TEST =====");

        CharacterManager emptyManager = new CharacterManager();

        System.out.println(
            "Total karakter: " + emptyManager.getTotalCharacters()
        );

        System.out.println(
            "Rata-rata level: " + emptyManager.getAverageLevel()
        );

        System.out.println(
            "Find strongest: " + emptyManager.findStrongest()
        );

        // =====================================
        // PENGUJIAN OBJECT REFERENCE
        // =====================================

        System.out.println("\n===== OBJECT REFERENCE TEST =====");

        Character a = new Character(
            "ReferenceTest",
            CharacterType.WARRIOR,
            5
        );

        Character b = a;

        b.setLevel(8);

        System.out.println("Level a: " + a.getLevel());
        System.out.println("Level b: " + b.getLevel());
        System.out.println("Apakah a dan b objek yang sama? " + (a == b));

        // Membuat objek independen
        Character c = new Character(
            a.getName(),
            a.getType(),
            a.getLevel()
        );

        System.out.println(
            "Apakah a dan c objek yang sama? " + (a == c)
        );

        System.out.println(
            "Apakah a dan c dianggap sama berdasarkan equals()? "
            + a.equals(c)
        );

        // =====================================
        // SELESAI
        // =====================================

        System.out.println("\n====================================");
        System.out.println("       SEMUA PENGUJIAN SELESAI");
        System.out.println("====================================");
    }
}
