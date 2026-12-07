package com.mycompany.sushilaww.model;

/**
 * Interface yang menjadi kontrak bagi class
 * yang memiliki fitur pengelolaan stok bahan baku.
 */
// INTERFACE (Pert. 9): kontrak untuk benda yang punya stok
public interface KelolaStok {
    
    /**
 * Nilai stok minimum default yang digunakan sebagai batas stok.
 */
    // Konstanta interface (otomatis public static final)
    double STOK_MINIMUM_DEFAULT = 100;

    /**
 * Menambahkan jumlah stok bahan baku.
 *
 * @param jumlah jumlah stok yang akan ditambahkan
 */
    void tambahStok(double jumlah);

    /**
 * Mengurangi jumlah stok bahan baku.
 *
 * @param jumlah jumlah stok yang akan dikurangi
 * @throws StokTidakCukupException jika stok tidak mencukupi
 */
    void kurangiStok(double jumlah) throws StokTidakCukupException;

    /**
 * Memeriksa apakah jumlah stok sudah mencapai batas minimum.
 *
 * @return true jika stok menipis, false jika stok masih mencukupi
 */
    boolean isStokMenipis();
}
