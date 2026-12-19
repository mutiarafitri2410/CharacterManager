
package com.unpri.charactermanager.model;

import java.util.ArrayList;

/**
 * Class CharacterManager digunakan untuk mengelola
 * kumpulan objek Character.
 *
 * Class ini menyediakan fitur menambah, mencari,
 * menghapus, menghitung, dan menganalisis karakter.
 *
 * @author Mutiara Fitri Salbilla Harahap
 * @version 2.0
 */
public class CharacterManager {

    /**
     * Menyimpan daftar karakter yang dikelola.
     * Dibuat private untuk menjaga encapsulation.
     */
    private final ArrayList<Character> characters;

    /**
     * Constructor untuk membuat CharacterManager baru
     * dengan daftar karakter kosong.
     */
    public CharacterManager() {
        characters = new ArrayList<>();
    }

    /**
     * Menambahkan karakter baru ke dalam daftar.
     *
     * Nama karakter yang sudah terdaftar tidak boleh
     * ditambahkan kembali.
     *
     * @param character objek Character yang akan ditambahkan.
     * @return true jika berhasil ditambahkan,
     *         false jika karakter null atau nama duplikat.
     */
    public boolean addCharacter(Character character) {

        if (character == null) {
            return false;
        }

        if (findByName(character.getName()) != null) {
            System.out.println(
                "Gagal! Nama " + character.getName()
                + " sudah terdaftar."
            );
            return false;
        }

        characters.add(character);
        return true;
    }

    /**
     * Mencari karakter berdasarkan nama.
     * Pencarian tidak membedakan huruf besar dan kecil.
     *
     * @param name nama karakter yang dicari.
     * @return objek Character jika ditemukan,
     *         atau null jika tidak ditemukan.
     */
    public Character findByName(String name) {

        if (name == null) {
            return null;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name.trim())) {
                return character;
            }
        }

        return null;
    }

    /**
     * Menghapus karakter berdasarkan nama.
     *
     * @param name nama karakter yang akan dihapus.
     * @return true jika karakter berhasil dihapus,
     *         false jika karakter tidak ditemukan.
     */
    public boolean removeCharacter(String name) {

        Character character = findByName(name);

        if (character == null) {
            return false;
        }

        characters.remove(character);
        return true;
    }

    /**
     * Menghitung jumlah karakter yang tersimpan.
     *
     * @return jumlah karakter dalam daftar.
     */
    public int getTotalCharacters() {
        return characters.size();
    }

    /**
     * Mengembalikan salinan daftar karakter.
     *
     * Menggunakan defensive copy agar perubahan pada
     * struktur daftar hasil tidak memengaruhi daftar asli.
     *
     * @return ArrayList baru yang berisi referensi objek karakter.
     */
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    /**
     * Menghitung rata-rata level seluruh karakter.
     *
     * Jika daftar karakter kosong, method mengembalikan 0.0
     * untuk menghindari pembagian dengan nol.
     *
     * @return rata-rata level karakter atau 0.0 jika kosong.
     */
    public double getAverageLevel() {

        if (characters.isEmpty()) {
            return 0.0;
        }

        int totalLevel = 0;

        for (Character character : characters) {
            totalLevel += character.getLevel();
        }

        return (double) totalLevel / characters.size();
    }

    /**
     * Mencari seluruh karakter berdasarkan tipe.
     *
     * @param type tipe karakter yang ingin dicari.
     * @return ArrayList berisi karakter dengan tipe yang sesuai.
     *         Mengembalikan daftar kosong jika type null
     *         atau tidak ada karakter yang cocok.
     */
    public ArrayList<Character> findByType(CharacterType type) {

        ArrayList<Character> result = new ArrayList<>();

        if (type == null) {
            return result;
        }

        for (Character character : characters) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    /**
     * Mencari karakter dengan level tertinggi.
     *
     * Jika terdapat beberapa karakter dengan level tertinggi
     * yang sama, karakter pertama yang ditemukan dikembalikan.
     *
     * @return karakter dengan level tertinggi,
     *         atau null jika daftar kosong.
     */
    public Character findStrongest() {

        if (characters.isEmpty()) {
            return null;
        }

        Character strongest = characters.get(0);

        for (Character character : characters) {
            if (character.getLevel() > strongest.getLevel()) {
                strongest = character;
            }
        }

        return strongest;
    }
}
