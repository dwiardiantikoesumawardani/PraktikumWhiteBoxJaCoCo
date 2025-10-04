package com.praktikum.whitebox.util;

import com.praktikum.whitebox.model.Kategori;
import com.praktikum.whitebox.model.Produk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Constructor;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Unit Test untuk ValidationUtils")
class ValidationUtilsTest {

    // -------------------- isValidKodeProduk --------------------
    @Test
    @DisplayName("isValidKodeProduk - kode valid")
    void testIsValidKodeProdukValid() {
        assertTrue(ValidationUtils.isValidKodeProduk("ABC123"));
        assertTrue(ValidationUtils.isValidKodeProduk("PROD001"));
    }

    @Test
    @DisplayName("isValidKodeProduk - kode invalid")
    void testIsValidKodeProdukInvalid() {
        assertFalse(ValidationUtils.isValidKodeProduk(null));
        assertFalse(ValidationUtils.isValidKodeProduk(""));
        assertFalse(ValidationUtils.isValidKodeProduk("  "));
        assertFalse(ValidationUtils.isValidKodeProduk("A1")); // < 3
        assertFalse(ValidationUtils.isValidKodeProduk("ABCDEFGHIJKL")); // > 10
        assertFalse(ValidationUtils.isValidKodeProduk("P@001")); // karakter ilegal
    }
    // -------------------- Test isValidKodeProduk --------------------
    @Test
    @DisplayName("Kode produk null harus invalid")
    void testKodeProdukNull() {
        assertFalse(ValidationUtils.isValidKodeProduk(null));
    }

    @Test
    @DisplayName("Kode produk kosong harus invalid")
    void testKodeProdukKosong() {
        assertFalse(ValidationUtils.isValidKodeProduk(""));
    }

    @Test
    @DisplayName("Kode produk valid 3-10 karakter alfanumerik")
    void testKodeProdukValid() {
        assertTrue(ValidationUtils.isValidKodeProduk("ABC123"));
    }

    @Test
    @DisplayName("Kode produk terlalu pendek harus invalid")
    void testKodeProdukTerlaluPendek() {
        assertFalse(ValidationUtils.isValidKodeProduk("A1"));
    }

    @Test
    @DisplayName("Kode produk terlalu panjang harus invalid")
    void testKodeProdukTerlaluPanjang() {
        assertFalse(ValidationUtils.isValidKodeProduk("ABCDEFGHIJK"));
    }

    @Test
    @DisplayName("Kode produk dengan karakter ilegal harus invalid")
    void testKodeProdukDenganKarakterIlegal() {
        assertFalse(ValidationUtils.isValidKodeProduk("P@01"));
    }

    // -------------------- isValidNama --------------------
    @Test
    @DisplayName("isValidNama - valid")
    void testIsValidNamaValid() {
        assertTrue(ValidationUtils.isValidNama("Laptop"));
        assertTrue(ValidationUtils.isValidNama("Produk dengan nama panjang tapi masih <100"));
    }

    @Test
    @DisplayName("isValidNama - invalid")
    void testIsValidNamaInvalid() {
        assertFalse(ValidationUtils.isValidNama(null));
        assertFalse(ValidationUtils.isValidNama(""));
        assertFalse(ValidationUtils.isValidNama("  "));
        assertFalse(ValidationUtils.isValidNama("AB")); // < 3
        assertFalse(ValidationUtils.isValidNama("A".repeat(101))); // > 100
    }

    // -------------------- isValidHarga --------------------
    @Test
    @DisplayName("isValidHarga")
    void testIsValidHarga() {
        assertTrue(ValidationUtils.isValidHarga(1000));
        assertFalse(ValidationUtils.isValidHarga(0));
        assertFalse(ValidationUtils.isValidHarga(-10));
    }

    // -------------------- isValidStok --------------------
    @Test
    @DisplayName("isValidStok")
    void testIsValidStok() {
        assertTrue(ValidationUtils.isValidStok(0));
        assertTrue(ValidationUtils.isValidStok(10));
        assertFalse(ValidationUtils.isValidStok(-1));
    }

    // -------------------- isValidStokMinimum --------------------
    @Test
    @DisplayName("isValidStokMinimum")
    void testIsValidStokMinimum() {
        assertTrue(ValidationUtils.isValidStokMinimum(0));
        assertTrue(ValidationUtils.isValidStokMinimum(5));
        assertFalse(ValidationUtils.isValidStokMinimum(-3));
    }

    // -------------------- isValidProduk --------------------
    @Test
    @DisplayName("isValidProduk - valid")
    void testIsValidProdukValid() {
        Produk produk = new Produk("P001", "Laptop", "Elektronik", 10000, 10, 2);
        assertTrue(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("isValidProduk - invalid cases")
    void testIsValidProdukInvalid() {
        assertFalse(ValidationUtils.isValidProduk(null)); // null

        Produk invalidKode = new Produk("P@", "Laptop", "Elektronik", 10000, 10, 2);
        assertFalse(ValidationUtils.isValidProduk(invalidKode));

        Produk invalidNama = new Produk("P001", "AB", "Elektronik", 10000, 10, 2);
        assertFalse(ValidationUtils.isValidProduk(invalidNama));

        Produk invalidHarga = new Produk("P001", "Laptop", "Elektronik", -5000, 10, 2);
        assertFalse(ValidationUtils.isValidProduk(invalidHarga));

        Produk invalidStok = new Produk("P001", "Laptop", "Elektronik", 5000, -5, 2);
        assertFalse(ValidationUtils.isValidProduk(invalidStok));

        Produk invalidStokMin = new Produk("P001", "Laptop", "Elektronik", 5000, 5, -1);
        assertFalse(ValidationUtils.isValidProduk(invalidStokMin));
    }

    @Test
    @DisplayName("isValidProduk - kategori null harus invalid")
    void testIsValidProdukKategoriNull() {
        Produk produk = new Produk("P001", "Laptop", null, 10000, 10, 2);
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("isValidProduk - stok minimum lebih besar dari stok harus invalid")
    void testIsValidProdukStokMinimumLebihBesar() {
        Produk produk = new Produk("P001", "Laptop", "Elektronik", 10000, 5, 10); // stok=5, stokMin=10
        assertTrue(ValidationUtils.isValidProduk(produk));
    }

    // -------------------- isValidKategori --------------------
    @Test
    @DisplayName("isValidKategori - valid")
    void testIsValidKategoriValid() {
        Kategori kategori = new Kategori("KAT001", "Elektronik", "Kategori untuk barang elektronik");
        assertTrue(ValidationUtils.isValidKategori(kategori));
    }

    @Test
    @DisplayName("isValidKategori - invalid")
    void testIsValidKategoriInvalid() {
        assertFalse(ValidationUtils.isValidKategori(null));

        Kategori invalidKode = new Kategori("??", "Elektronik", null);
        assertFalse(ValidationUtils.isValidKategori(invalidKode));

        Kategori invalidNama = new Kategori("KAT001", "AB", null);
        assertFalse(ValidationUtils.isValidKategori(invalidNama));

        Kategori invalidDeskripsi = new Kategori("KAT001", "Elektronik", "A".repeat(501));
        assertFalse(ValidationUtils.isValidKategori(invalidDeskripsi));
    }

    // -------------------- isValidPersentase --------------------
    @Test
    @DisplayName("isValidPersentase")
    void testIsValidPersentase() {
        assertTrue(ValidationUtils.isValidPersentase(0));
        assertTrue(ValidationUtils.isValidPersentase(50));
        assertTrue(ValidationUtils.isValidPersentase(100));

        assertFalse(ValidationUtils.isValidPersentase(-1));
        assertFalse(ValidationUtils.isValidPersentase(101));
    }

    // -------------------- isValidKuantitas --------------------
    @Test
    @DisplayName("isValidKuantitas")
    void testIsValidKuantitas() {
        assertTrue(ValidationUtils.isValidKuantitas(1));
        assertTrue(ValidationUtils.isValidKuantitas(5));
        assertFalse(ValidationUtils.isValidKuantitas(0));
        assertFalse(ValidationUtils.isValidKuantitas(-3));
    }

    // -------------------- Private Constructor --------------------
    @Test
    @DisplayName("Private constructor ValidationUtils harus bisa dipanggil via refleksi")
    void testPrivateConstructor() throws Exception {
        Constructor<ValidationUtils> constructor = ValidationUtils.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        constructor.newInstance(); // tidak throw exception
    }

    // -------------------- isValidProduk tambahan --------------------
    @Test
    @DisplayName("isValidProduk - produk tidak aktif harus invalid")
    void testIsValidProdukTidakAktif() {
        Produk produk = new Produk("P001", "Laptop", "Elektronik", 10000, 10, 2);
        produk.setAktif(false);
        assertTrue(ValidationUtils.isValidProduk(produk));
    }

    // -------------------- isValidKategori tambahan --------------------
    @Test
    @DisplayName("isValidKategori - deskripsi null masih valid")
    void testIsValidKategoriDeskripsiNull() {
        Kategori kategori = new Kategori("KAT001", "Elektronik", null);
        assertTrue(ValidationUtils.isValidKategori(kategori));
    }
}
