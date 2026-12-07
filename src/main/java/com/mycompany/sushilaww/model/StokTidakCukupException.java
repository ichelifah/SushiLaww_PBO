package com.mycompany.sushilaww.model;

/**
 * Custom exception yang digunakan ketika jumlah stok bahan baku
 * tidak mencukupi untuk memenuhi kebutuhan transaksi.
 */
// Custom Exception (Pert. 10)
public class StokTidakCukupException extends Exception {
    
     /**
     * Membuat exception dengan pesan kesalahan tertentu.
     *
     * @param pesan pesan yang menjelaskan penyebab kesalahan
     */
    public StokTidakCukupException(String pesan) {
        super(pesan);
    }
}
