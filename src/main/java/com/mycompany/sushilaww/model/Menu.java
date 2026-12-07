package com.mycompany.sushilaww.model;

import java.util.ArrayList;

// SUBCLASS dari Produk (Pert. 6)

/**
 * Class Menu merupakan subclass dari Produk.
 * Digunakan untuk menyimpan informasi menu makanan,
 * harga, dan daftar bahan yang digunakan dalam resep.
 */
public class Menu extends Produk {
    private double harga;
    // Composition (Pert. 11): ItemResep dibuat di dalam class Menu
    private ArrayList<ItemResep> resep = new ArrayList<>();

    /**
     * Constructor untuk membuat menu baru.
     *
     * @param kode kode menu
     * @param nama nama menu
     * @param harga harga menu
     */
    public Menu(String kode, String nama, double harga) {
        super(kode, nama);
        setHarga(harga);
    }

    /**
     * Mengambil harga menu.
     *
     * @return harga menu
     */
    public double getHarga() {
        return this.harga;
    }

    // Validasi: harga harus lebih dari 0
    
    /**
     * Mengubah harga menu.
     *
     * @param harga harga baru
     * @throws IllegalArgumentException jika harga kurang dari atau sama dengan 0
     */
    public void setHarga(double harga) {
        if (harga <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari 0!");
        }
        this.harga = harga;
    }

    /**
     * Menambahkan bahan baku beserta takaran yang digunakan
     * ke dalam resep menu.
     *
     * @param bahan bahan baku yang digunakan
     * @param takaranPerPorsi jumlah bahan untuk satu porsi
     */
    public void tambahBahan(BahanBaku bahan, double takaranPerPorsi) {
        resep.add(new ItemResep(bahan, takaranPerPorsi));
    }

    /**
     * Mengambil daftar resep menu.
     *
     * @return daftar item resep
     */
    public ArrayList<ItemResep> getResep() {
        return this.resep;
    }

    // Cek apakah bahan ini dipakai di resep menu
    
    /**
     * Memeriksa apakah bahan baku tertentu digunakan
     * dalam resep menu.
     *
     * @param bahan bahan baku yang diperiksa
     * @return true jika bahan digunakan, false jika tidak
     */
    public boolean memakaiBahan(BahanBaku bahan) {
        for (ItemResep item : resep) {
            if (item.getBahan() == bahan) {
                return true;
            }
        }
        return false;
    }

    /**
     * Mengubah daftar resep menjadi teks.
     *
     * @return teks berisi daftar bahan dalam resep
     */
    public String getTeksResep() {
        String teks = "";
        for (int i = 0; i < resep.size(); i++) {
            teks = teks + resep.get(i).toString();
            if (i < resep.size() - 1) {
                teks = teks + ", ";
            }
        }
        return teks;
    }

    /**
     * Mengembalikan jenis produk.
     *
     * @return jenis produk yaitu Menu
     */
    @Override
    public String getJenis() {
        return "Menu";
    }

    // Method Overriding
    
    /**
     * Menghasilkan informasi menu, termasuk harga dan resep.
     *
     * @return informasi menu
     */
    @Override
    public String getInfo() {
        return super.getInfo() + String.format(" | Rp %,.0f | Resep: %s", harga, getTeksResep());
    }
}
