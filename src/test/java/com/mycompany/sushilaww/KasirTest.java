package com.mycompany.sushilaww;

import com.mycompany.sushilaww.model.StokTidakCukupException;
import com.mycompany.sushilaww.model.SushiLawwData;
import com.mycompany.sushilaww.model.BahanBaku;
import com.mycompany.sushilaww.model.Menu;
import com.mycompany.sushilaww.model.LaporanPenjualan;
import com.mycompany.sushilaww.model.Transaksi;
import com.mycompany.sushilaww.model.Kasir;
import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class KasirTest {
    
    private BahanBaku nasi;
    private BahanBaku nori;
    private Menu salmonRoll;
    private Kasir kasir;
    private LaporanPenjualan laporan;
    
    @BeforeEach
    void setUp() {
        nasi = new BahanBaku("B01", "Nasi Sushi", "gram", 500, 100);
        nori = new BahanBaku("B02", "Nori", "lembar", 10, 2);
        
        salmonRoll = new Menu("M01", "Salmon Roll", 25000);
        salmonRoll.tambahBahan(nasi, 80);
        salmonRoll.tambahBahan(nori, 1);
        
        kasir = new Kasir("Admin");
        laporan = new LaporanPenjualan();
        
        SushiLawwData.daftarBahan = new ArrayList<>();
        SushiLawwData.daftarBahan.add(nasi);
        SushiLawwData.daftarBahan.add(nori);
        
        Transaksi.totalTransaksi = 0;
    }
    
    @Test
    void testTransaksiBerhasilMengurangiStok() throws Exception {
        Transaksi transaksi = new Transaksi();
        transaksi.tambahPesanan(salmonRoll, 2);
        
        kasir.simpanTransaksi(transaksi, laporan);
        
        assertEquals(340, nasi.getJumlahStok());
        assertEquals(8, nori.getJumlahStok());
        assertEquals(1, laporan.getDaftarTransaksi().size());
    }
    
    @Test
    void testStokTidakCukupTidakMengubahStok() {
        nasi.setJumlahStok(100);
        
        Transaksi transaksi = new Transaksi();
        transaksi.tambahPesanan(salmonRoll, 2);
        
        assertThrows(
            StokTidakCukupException.class,
            () -> kasir.simpanTransaksi(transaksi, laporan));
        
        assertEquals(100, nasi.getJumlahStok());
        assertEquals(10, nori.getJumlahStok());
        assertTrue(laporan.getDaftarTransaksi().isEmpty());
    }
    
    @Test
    void testTransaksiKosongDitolak() {
        Transaksi transaksi = new Transaksi();
        
        assertThrows(
        IllegalArgumentException.class,
        () -> kasir.simpanTransaksi(transaksi, laporan)
        );
        assertTrue(laporan.getDaftarTransaksi().isEmpty());
    }
    
    @Test
    void testKebutuhanBahanDariBeberapaPesananDIjumlahkan() {
        Menu tunaRoll = new Menu("M02", "Tuna Roll", 23000);
        tunaRoll.tambahBahan(nasi, 60);
        
        Transaksi transaksi = new Transaksi();
        transaksi.tambahPesanan(salmonRoll, 2);
        transaksi.tambahPesanan(tunaRoll, 1);
        
        assertEquals( 
            220.0,
            transaksi.hitungKebutuhanBahan().get("B01")
        );
    }
    @Test
    void testStokNegatifDitolak() {
        assertThrows(
            IllegalArgumentException.class,
            () -> nasi.setJumlahStok(-10)
        );
    }
    
}
    