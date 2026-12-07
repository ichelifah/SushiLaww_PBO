package com.mycompany.sushilaww.controller;

import com.mycompany.sushilaww.model.BahanBaku;
import com.mycompany.sushilaww.model.Menu;
import com.mycompany.sushilaww.model.StokTidakCukupException;
import com.mycompany.sushilaww.model.SushiLawwData;

/**
 * controller untuk mengatur perubahan stok bahan baku.
 */
public class StokController {
    
    /**
     * Menambahkan jumlah stok bahan baku.
     * 
     * @param jumlah jumlah stok yang ditambahkan stoknya
     * @throws jumlah jumlah stok yang ditambahkan
     */
    public void tambahStok(BahanBaku bahan, double jumlah) {
        bahan.tambahStok(jumlah);
    }
    
    /**
     * Mengurangi jumlah stok bahan baku.
     * 
     * @param bahan bahan baku yang akan dikurangi stoknya
     * @param jumlah jumlah stok yang dikurangi
     * @throws StokTidakCukupException jika stok tidak mencukupi
     */
    public void kurangiStok(BahanBaku bahan, double jumlah)
            throws StokTidakCukupException {
        bahan.kurangiStok(jumlah);
    }
    
    
/**
 * Menambahkan bahan baku baru ke daftar bahan.
 *
 * @param kode kode bahan baku
 * @param nama nama bahan baku
 * @param satuan satuan bahan baku
 * @param stok jumlah stok awal
 * @param minimum batas minimum stok, boleh null
 * @return objek bahan baku yang berhasil dibuat
 */
public BahanBaku tambahBahan(
        String kode, String nama, String satuan,
        double stok, Double minimum) {

    BahanBaku bahan;

    if (minimum == null) {
        bahan = new BahanBaku(kode, nama, satuan, stok);
    } else {
        bahan = new BahanBaku(kode, nama, satuan, stok, minimum);
    }

    SushiLawwData.daftarBahan.add(bahan);
    return bahan;
}

/**
 * Mengubah informasi bahan baku.
 *
 * @param bahan bahan baku yang akan diubah
 * @param nama nama baru
 * @param satuan satuan baru
 * @param stok jumlah stok baru
 * @param minimum batas minimum stok baru
 */
public void ubahBahan(
        BahanBaku bahan, String nama, String satuan,
        double stok, double minimum) {

    bahan.setNama(nama);
    bahan.setSatuan(satuan);
    bahan.setJumlahStok(stok);
    bahan.setStokMinimum(minimum);
}

/**
 * Menghapus bahan baku jika tidak digunakan dalam resep menu.
 *
 * @param bahan bahan baku yang akan dihapus
 * @return true jika berhasil dihapus, false jika masih digunakan
 */
public boolean hapusBahan(BahanBaku bahan) {

    for (Menu menu : SushiLawwData.daftarMenu) {
        if (menu.memakaiBahan(bahan)) {
            return false;
        }
    }

    return SushiLawwData.daftarBahan.remove(bahan);
}

}
