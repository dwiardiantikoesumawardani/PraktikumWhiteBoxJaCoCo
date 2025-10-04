package com.praktikum.whitebox.service;

import com.praktikum.whitebox.model.Produk;
import com.praktikum.whitebox.repository.RepositoryProduk;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
@DisplayName("Test Service Inventaris dengan Mocking")
public class ServiceInventarisTest {
    @Mock
    private RepositoryProduk mockRepositoryProduk;
    private ServiceInventaris serviceInventaris;
    private Produk produkTest;
    @BeforeEach
    void setUp() {
        serviceInventaris = new ServiceInventaris(mockRepositoryProduk);
        produkTest = new Produk("PROD001", "Laptop Gaming", "Elektronik",
                15000000, 10, 5);
    }
    @Test
    @DisplayName("Tambah produk berhasil - semua kondisi valid")
    void testTambahProdukBerhasil() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.empty());
        when(mockRepositoryProduk.simpan(produkTest)).thenReturn(true);
// Act
        boolean hasil = serviceInventaris.tambahProduk(produkTest);
// Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).cariByKode("PROD001");
        verify(mockRepositoryProduk).simpan(produkTest);
    }
    @Test
    @DisplayName("Tambah produk gagal - produk sudah ada")
    void testTambahProdukGagalSudahAda() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));


// Act
        boolean hasil = serviceInventaris.tambahProduk(produkTest);
// Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk).cariByKode("PROD001");
        verify(mockRepositoryProduk, never()).simpan(any(Produk.class));
    }
    @Test
    @DisplayName("Keluar stok berhasil - stok mencukupi")
    void testKeluarStokBerhasil() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001",
                5)).thenReturn(true);
// Act
        boolean hasil = serviceInventaris.keluarStok("PROD001", 5);
// Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).updateStok("PROD001", 5);
    }
    @Test
    @DisplayName("Keluar stok gagal - stok tidak mencukupi")
    void testKeluarStokGagalStokTidakMencukupi() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
// Act
        boolean hasil = serviceInventaris.keluarStok("PROD001", 15);
// Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(),
                anyInt());
    }
    @Test
    @DisplayName("Hitung total nilai inventaris")
    void testHitungTotalNilaiInventaris() {
// Arrange
        Produk produk1 = new Produk("PROD001", "Laptop", "Elektronik",
                10000000, 2, 1);
        Produk produk2 = new Produk("PROD002", "Mouse", "Elektronik",
                500000, 5, 2);
        Produk produkNonAktif = new Produk("PROD003", "Keyboard",
                "Elektronik", 300000, 3, 1);
        produkNonAktif.setAktif(false);
        List<Produk> semuaProduk = Arrays.asList(produk1, produk2,
                produkNonAktif);
        when(mockRepositoryProduk.cariSemua()).thenReturn(semuaProduk);

// Act
        double totalNilai =
                serviceInventaris.hitungTotalNilaiInventaris();
// Assert
        double expected = (10000000 * 2) + (500000 * 5); // hanya produk aktif
        assertEquals(expected, totalNilai, 0.001);
        verify(mockRepositoryProduk).cariSemua();
    }
    @Test
    @DisplayName("Get produk stok menipis")
    void testGetProdukStokMenipis() {
// Arrange
        Produk produkStokAman = new Produk("PROD001", "Laptop",
                "Elektronik", 10000000, 10, 5);
        Produk produkStokMenipis = new Produk("PROD002", "Mouse",
                "Elektronik", 500000, 3, 5);
        List<Produk> produkMenipis =
                Collections.singletonList(produkStokMenipis);
        when(mockRepositoryProduk.cariProdukStokMenipis()).thenReturn(produkMenipis);
// Act
        List<Produk> hasil = serviceInventaris.getProdukStokMenipis();
// Assert
        assertEquals(1, hasil.size());
        assertEquals("PROD002", hasil.get(0).getKode());
        verify(mockRepositoryProduk).cariProdukStokMenipis();
    }
    // ======================= Tambahan Test Cases =======================

    @Test
    @DisplayName("Masuk stok gagal - kode invalid")
    void testMasukStokKodeInvalid() {
        boolean result = serviceInventaris.masukStok("", 5);
        assertFalse(result);
    }

    @Test
    @DisplayName("Masuk stok gagal - jumlah <= 0")
    void testMasukStokJumlahInvalid() {
        boolean result = serviceInventaris.masukStok("PROD001", 0);
        assertFalse(result);
    }

    @Test
    @DisplayName("Masuk stok berhasil - produk aktif")
    void testMasukStokBerhasil() {
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001", 15)).thenReturn(true);

        boolean result = serviceInventaris.masukStok("PROD001", 5);
        assertTrue(result);
        verify(mockRepositoryProduk).updateStok("PROD001", 15);
    }

    @Test
    @DisplayName("Hapus produk gagal - kode invalid")
    void testHapusProdukKodeInvalid() {
        boolean result = serviceInventaris.hapusProduk("");
        assertFalse(result);
    }

    @Test
    @DisplayName("Hapus produk gagal - stok masih ada")
    void testHapusProdukStokMasihAda() {
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        boolean result = serviceInventaris.hapusProduk("PROD001");
        assertFalse(result);
    }

    @Test
    @DisplayName("Hapus produk berhasil - stok 0")
    void testHapusProdukBerhasil() {
        produkTest.setStok(0);
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.hapus("PROD001")).thenReturn(true);

        boolean result = serviceInventaris.hapusProduk("PROD001");
        assertTrue(result);
    }

    @Test
    @DisplayName("Update stok gagal - stok baru negatif")
    void testUpdateStokNegatif() {
        boolean result = serviceInventaris.updateStok("PROD001", -1);
        assertFalse(result);
    }

    @Test
    @DisplayName("Update stok gagal - produk tidak ditemukan")
    void testUpdateStokProdukTidakAda() {
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.empty());
        boolean result = serviceInventaris.updateStok("PROD001", 10);
        assertFalse(result);
    }

    @Test
    @DisplayName("Update stok berhasil")
    void testUpdateStokBerhasil() {
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001", 20)).thenReturn(true);

        boolean result = serviceInventaris.updateStok("PROD001", 20);
        assertTrue(result);
    }

    @Test
    @DisplayName("Hitung total stok hanya produk aktif")
    void testHitungTotalStok() {
        Produk p1 = new Produk("P1", "Laptop", "Elektronik", 1000000, 2, 1);
        Produk p2 = new Produk("P2", "Mouse", "Elektronik", 50000, 3, 1);
        Produk p3 = new Produk("P3", "Keyboard", "Elektronik", 20000, 4, 1);
        p3.setAktif(false); // tidak dihitung

        when(mockRepositoryProduk.cariSemua()).thenReturn(Arrays.asList(p1, p2, p3));

        int totalStok = serviceInventaris.hitungTotalStok();
        assertEquals(5, totalStok); // 2 + 3
    }

    @Test
    @DisplayName("Cari produk by kode - invalid")
    void testCariProdukByKodeInvalid() {
        Optional<Produk> result = serviceInventaris.cariProdukByKode("");
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Cari produk by nama")
    void testCariProdukByNama() {
        when(mockRepositoryProduk.cariByNama("Laptop")).thenReturn(Collections.singletonList(produkTest));
        List<Produk> result = serviceInventaris.cariProdukByNama("Laptop");
        assertEquals(1, result.size());
    }

    @Test
    @DisplayName("Cari produk by kategori")
    void testCariProdukByKategori() {
        when(mockRepositoryProduk.cariByKategori("Elektronik")).thenReturn(Collections.singletonList(produkTest));
        List<Produk> result = serviceInventaris.cariProdukByKategori("Elektronik");
        assertEquals(1, result.size());
    }

    @Test
    @DisplayName("Get produk stok habis")
    void testGetProdukStokHabis() {
        Produk habis = new Produk("P1", "Monitor", "Elektronik", 1000000, 0, 1);
        when(mockRepositoryProduk.cariProdukStokHabis()).thenReturn(Collections.singletonList(habis));

        List<Produk> result = serviceInventaris.getProdukStokHabis();
        assertEquals(1, result.size());
        assertEquals("P1", result.get(0).getKode());
    }

    @Test
    @DisplayName("Keluar stok gagal - kode invalid")
    void testKeluarStokKodeInvalid() {
        boolean result = serviceInventaris.keluarStok("", 5);
        assertFalse(result);
    }

    @Test
    @DisplayName("Keluar stok gagal - produk tidak aktif")
    void testKeluarStokProdukTidakAktif() {
        produkTest.setAktif(false);
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        boolean result = serviceInventaris.keluarStok("PROD001", 2);
        assertFalse(result);
    }
    @Test
    @DisplayName("Tambah produk gagal - produk invalid")
    void testTambahProdukInvalid() {
        boolean hasil = serviceInventaris.tambahProduk(null); // produk null dianggap invalid
        assertFalse(hasil);
    }

    @Test
    @DisplayName("Cari produk by kode - valid ditemukan")
    void testCariProdukByKodeValid() {
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        Optional<Produk> result = serviceInventaris.cariProdukByKode("PROD001");
        assertTrue(result.isPresent());
        assertEquals("PROD001", result.get().getKode());
    }

    @Test
    @DisplayName("Cari produk by nama - invalid (empty)")
    void testCariProdukByNamaInvalid() {
        List<Produk> result = serviceInventaris.cariProdukByNama("");
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Cari produk by kategori - invalid (null)")
    void testCariProdukByKategoriInvalid() {
        List<Produk> result = serviceInventaris.cariProdukByKategori(null);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Masuk stok gagal - produk tidak ditemukan")
    void testMasukStokProdukTidakAda() {
        when(mockRepositoryProduk.cariByKode("PRODXXX")).thenReturn(Optional.empty());
        boolean result = serviceInventaris.masukStok("PRODXXX", 5);
        assertFalse(result);
    }

    @Test
    @DisplayName("Keluar stok gagal - produk tidak ditemukan")
    void testKeluarStokProdukTidakAda() {
        when(mockRepositoryProduk.cariByKode("PRODXXX")).thenReturn(Optional.empty());
        boolean result = serviceInventaris.keluarStok("PRODXXX", 5);
        assertFalse(result);
    }
    @Test
    @DisplayName("Hapus produk gagal - produk tidak ditemukan")
    void testHapusProdukTidakAda() {
        when(mockRepositoryProduk.cariByKode("PRODXXX")).thenReturn(Optional.empty());
        boolean result = serviceInventaris.hapusProduk("PRODXXX");
        assertFalse(result);
    }

    @Test
    @DisplayName("Update stok gagal - produk tidak aktif")
    void testUpdateStokProdukTidakAktif() {
        produkTest.setAktif(false);
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        boolean result = serviceInventaris.updateStok("PROD001", 20);
        assertFalse(result);
    }
    @Test
    @DisplayName("Keluar stok gagal - jumlah <= 0")
    void testKeluarStokJumlahInvalid() {
        boolean result = serviceInventaris.keluarStok("PROD001", 0);
        assertFalse(result);
    }

    @Test
    @DisplayName("Masuk stok gagal - produk tidak aktif")
    void testMasukStokProdukTidakAktif() {
        produkTest.setAktif(false);
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        boolean result = serviceInventaris.masukStok("PROD001", 5);
        assertFalse(result);
    }

    @Test
    @DisplayName("Update stok gagal - kode invalid")
    void testUpdateStokKodeInvalid() {
        boolean result = serviceInventaris.updateStok("", 10);
        assertFalse(result);
    }

    @Test
    @DisplayName("Update stok gagal - produk null dari repository")
    void testUpdateStokProdukNull() {
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.ofNullable(null));
        boolean result = serviceInventaris.updateStok("PROD001", 5);
        assertFalse(result);
    }

}