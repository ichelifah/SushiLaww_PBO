package com.mycompany.sushilaww.model;

import java.io.Serializable;

/**
 * Class DetailTransaksi digunakan untuk menyimpan
 * informasi menu dan jumlah porsi dalam satu transaksi.
 */
// Satu baris pesanan: menu apa dan berapa porsi
public class DetailTransaksi implements Serializable {
    private Menu menu;
    private int jumlah;

    /**
 * Membuat detail transaksi berdasarkan menu dan jumlah pesanan.
 *
 * @param menu menu yang dipesan
 * @param jumlah jumlah porsi yang dipesan
 */
    public DetailTransaksi(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }

    /**
 * Mengambil menu yang dipesan.
 *
 * @return objek menu
 */
    public Menu getMenu() {
        return this.menu;
    }

    /**
 * Mengambil jumlah porsi yang dipesan.
 *
 * @return jumlah porsi
 */
    public int getJumlah() {
        return this.jumlah;
    }

    /**
 * Menghitung subtotal berdasarkan harga menu
 * dikalikan dengan jumlah porsi.
 *
 * @return total harga untuk detail pesanan
 */
    public double getSubtotal() {
        return menu.getHarga() * jumlah;
    }
}
