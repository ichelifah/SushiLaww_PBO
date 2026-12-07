package com.mycompany.sushilaww.controller;

import com.mycompany.sushilaww.model.Kasir;
import com.mycompany.sushilaww.model.LaporanPenjualan;
import com.mycompany.sushilaww.model.Menu;
import com.mycompany.sushilaww.model.StokTidakCukupException;
import com.mycompany.sushilaww.model.Transaksi;

/**
 * controller untuk mengatur proses transaksi penjualan.
 * Menghubungkan proses kasir dengan laporan penjualan.
 */
public class TransaksiController {
    
    private final Kasir kasir;
    private final LaporanPenjualan laporan;
    
    /**
     * Membuat controller transaksi.
     * 
     * @param kasir objek kasir yang memproses transaksi
     * @param laporan objek laporan untuk menyimpan transaksi
     */
    
    public TransaksiController(Kasir kasir, LaporanPenjualan laporan) {
        this.kasir = kasir;
        this.laporan = laporan;
    }
    
    /**
     * Memproses transaksi dan menyimpan hasilnya ke laporan.
     * 
     * @param transaksi transaksi yang akan diproses
     * @throws StokTidakCukupException jika stok bahan tidak mencukupi
     */
    public void simpanTransaksi(Transaksi transaksi)
            throws StokTidakCukupException {
        
        kasir.simpanTransaksi(transaksi, laporan);
    }
    
    public void tambahPesanan(Transaksi transaksi, Menu menu, int jumlah) {
    transaksi.tambahPesanan(menu, jumlah);
}

public void hapusPesananTerakhir(Transaksi transaksi) {
    transaksi.hapusPesananTerakhir();
}
}
