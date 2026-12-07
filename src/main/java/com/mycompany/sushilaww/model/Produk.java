package com.mycompany.sushilaww.model;

import java.io.Serializable;

/**
 * Abstract class yang menjadi superclass untuk Menu dan BahanBaku.
 * Mengimplementasikan Serializable agar objek Produk dapat disimpan
 * ke dalam file.
 */
// ABSTRACT CLASS (Pert. 9) sekaligus SUPERCLASS (Pert. 6) untuk Menu dan BahanBaku
// implements Serializable supaya bisa disimpan ke file (Pert. 11)
public abstract class Produk implements Serializable {
    // Encapsulation (Pert. 4): atribut dibuat private
    private String kode;
    private String nama;

    // Constructor (Pert. 3), this dipakai karena nama parameter sama dengan field
    /**
     * Constructor untuk membuat objek Produk.
     *
     * @param kode kode produk
     * @param nama nama produk
     */
    public Produk(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
    }

    // Getter dan Setter
    
    /**
     * Mengambil kode produk.
     *
     * @return kode produk
     */
    public String getKode() {
        return this.kode;
    }

    /**
     * Mengambil nama produk.
     *
     * @return nama produk
     */
    public String getNama() {
        return this.nama;
    }

    /**
     * Mengubah nama produk.
     *
     * @param nama nama baru produk
     * @throws IllegalArgumentException jika nama kosong
     */
    public void setNama(String nama) {
        if (nama.isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong!"); // throw (Pert. 10)
        }
        this.nama = nama;
    }

    // Abstract method (Pert. 9): wajib diisi subclass
    
    /**
     * Mengambil jenis produk.
     * Method ini wajib diimplementasikan oleh subclass.
     *
     * @return jenis produk
     */
    public abstract String getJenis();

    // Method ini akan di-override oleh subclass (Method Overriding)
    
    /**
     * Menghasilkan informasi dasar produk.
     *
     * @return informasi kode dan nama produk
     */
    public String getInfo() {
        return String.format("%-5s | %-16s", kode, nama);
    }

    // getInfo() yang dipanggil tergantung objek aslinya (dynamic binding, Pert. 7)
    
    /**
     * Menampilkan informasi produk ke console.
     */
    public void tampilkanInfo() {
        System.out.println(getInfo());
    }

    // Teks yang tampil di ComboBox
    /**
     * Menghasilkan representasi teks dari produk.
     *
     * @return kode dan nama produk
     */
    @Override
    public String toString() {
        return kode + " - " + nama;
    }
}
