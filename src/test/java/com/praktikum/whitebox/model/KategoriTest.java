package com.praktikum.whitebox.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Unit Test untuk Class Kategori")
class KategoriTest {

    @Test
    @DisplayName("Test default constructor dan setter/getter")
    void testDefaultConstructorAndSetters() {
        Kategori kategori = new Kategori();
        kategori.setKode("KAT001");
        kategori.setNama("Elektronik");
        kategori.setDeskripsi("Barang-barang elektronik");
        kategori.setAktif(false);

        assertEquals("KAT001", kategori.getKode());
        assertEquals("Elektronik", kategori.getNama());
        assertEquals("Barang-barang elektronik", kategori.getDeskripsi());
        assertFalse(kategori.isAktif()); // setter aktif = false
    }

    @Test
    @DisplayName("Test constructor dengan parameter")
    void testConstructorWithArgs() {
        Kategori kategori = new Kategori("KAT002", "Aksesoris", "Kategori aksesoris");
        assertEquals("KAT002", kategori.getKode());
        assertEquals("Aksesoris", kategori.getNama());
        assertEquals("Kategori aksesoris", kategori.getDeskripsi());
        assertTrue(kategori.isAktif()); // default aktif true
    }

    @ParameterizedTest
    @CsvSource({
            "KAT001, Elektronik, Desc1, KAT001, Lain, Desc2, true",
            "KAT001, Elektronik, Desc1, KAT002, Elektronik, Desc1, false"
    })
    @DisplayName("Test equals dengan kode sama & berbeda")
    void testEqualsParameterized(String kode1, String nama1, String desc1,
                                 String kode2, String nama2, String desc2,
                                 boolean expectedEqual) {
        Kategori k1 = new Kategori(kode1, nama1, desc1);
        Kategori k2 = new Kategori(kode2, nama2, desc2);

        if (expectedEqual) {
            assertEquals(k1, k2);
            assertEquals(k1.hashCode(), k2.hashCode());
        } else {
            assertNotEquals(k1, k2);
        }
    }

    @Test
    @DisplayName("Test equals dengan null dan beda class")
    void testEqualsWithNullAndDifferentClass() {
        Kategori k1 = new Kategori("KAT001", "Elektronik", "Desc");

        assertNotEquals(k1, null); // null
        assertNotEquals(k1, "String"); // beda class
    }

    @Test
    @DisplayName("Test equals dengan objek yang sama")
    void testEqualsSameObject() {
        Kategori k1 = new Kategori("KAT001", "Elektronik", "Desc");
        assertEquals(k1, k1); // referensi sama harus true
    }

    @ParameterizedTest
    @ValueSource(booleans = {true, false})
    @DisplayName("Test setAktif dengan parameterized")
    void testSetAktifParameterized(boolean aktif) {
        Kategori kategori = new Kategori("KAT005", "Test", "Desc");
        kategori.setAktif(aktif);
        assertEquals(aktif, kategori.isAktif());
    }

    @Test
    @DisplayName("Test toString menampilkan data kategori")
    void testToString() {
        Kategori kategori = new Kategori("KAT003", "Peralatan", "Kategori peralatan rumah");
        String result = kategori.toString();

        assertTrue(result.contains("KAT003"));
        assertTrue(result.contains("Peralatan"));
        assertTrue(result.contains("Kategori peralatan rumah"));
        assertTrue(result.contains("aktif=true"));
    }
}
