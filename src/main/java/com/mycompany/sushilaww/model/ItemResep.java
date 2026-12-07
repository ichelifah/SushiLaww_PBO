package com.mycompany.sushilaww.model;

import java.io.Serializable;

/**
 * Class ItemResep digunakan untuk menyimpan bahan baku
 * dan takaran yang dibutuhkan dalam satu porsi menu.
 */
// Satu bahan di dalam resep menu, contoh: Salmon 30 gram per porsi
public class ItemResep implements Serializable {
    private BahanBaku bahan; // Aggregation (Pert. 11): BahanBaku dibuat di luar
    private double takaranPerPorsi;

    /**
 * Membuat item resep dengan bahan baku dan takaran tertentu.
 *
 * @param bahan bahan baku yang digunakan
 * @param takaranPerPorsi jumlah bahan untuk satu porsi
 */
    public ItemResep(BahanBaku bahan, double takaranPerPorsi) {
        this.bahan = bahan;
        this.takaranPerPorsi = takaranPerPorsi;
    }

    /**
 * Mengambil objek bahan baku yang digunakan.
 *
 * @return objek bahan baku
 */
    public BahanBaku getBahan() {
        return this.bahan;
    }

    /**
 * Mengambil jumlah takaran bahan untuk satu porsi.
 *
 * @return takaran bahan per porsi
 */
    public double getTakaranPerPorsi() {
        return this.takaranPerPorsi;
    }

    /**
 * Mengubah informasi item resep menjadi teks.
 *
 * @return nama bahan, takaran, dan satuan bahan
 */
    @Override
    public String toString() {
        return bahan.getNama() + " " + takaranPerPorsi + " " + bahan.getSatuan();
    }
}
