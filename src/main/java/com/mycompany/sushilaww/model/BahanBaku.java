package com.mycompany.sushilaww.model;

/**
 * Class untuk mengelola bahan baku restoran.
 * BahanBaku merupakan turunan dari Produk dan menerapkan
 * interface KelolaStok.
 */
// SUBCLASS dari Produk (Pert. 6) dan implements interface KelolaStok (Pert. 9)
public class BahanBaku extends Produk implements KelolaStok {
    private String satuan;
    private double jumlahStok;
    private double stokMinimum;
    
    /**
     * Membuat objek bahan baku dengan stok minimum tertentu.
     *
     * @param kode kode bahan baku
     * @param nama nama bahan baku
     * @param satuan satuan bahan baku
     * @param jumlahStok jumlah stok awal
     * @param stokMinimum batas minimum stok
     */
    public BahanBaku(String kode, String nama, String satuan, double jumlahStok, double stokMinimum) {
        super(kode, nama); // super() wajib jadi baris pertama
        this.satuan = satuan;
        setJumlahStok(jumlahStok);
        setStokMinimum(stokMinimum);
    }

    /**
     * Membuat objek bahan baku dengan stok minimum default.
     *
     * @param kode kode bahan baku
     * @param nama nama bahan baku
     * @param satuan satuan bahan baku
     * @param jumlahStok jumlah stok awal
     */
    // Constructor overloading (Pert. 4): stok minimum pakai nilai default dari interface
    public BahanBaku(String kode, String nama, String satuan, double jumlahStok) {
        super(kode, nama);
        this.satuan = satuan;
        setJumlahStok(jumlahStok);
        this.stokMinimum = STOK_MINIMUM_DEFAULT;
    }

    /**
     * Mengambil satuan bahan baku.
     *
     * @return satuan bahan baku
     */
    public String getSatuan() {
        return this.satuan;
    }

    /**
     * Mengubah satuan bahan baku.
     *
     * @param satuan satuan baru
     */
    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    /**
     * Mengambil jumlah stok bahan baku.
     *
     * @return jumlah stok saat ini
     */
    public double getJumlahStok() {
        return this.jumlahStok;
    }

    /**
     * Mengubah jumlah stok dengan validasi agar tidak negatif.
     *
     * @param jumlahStok jumlah stok baru
     * @throws IllegalArgumentException jika jumlah stok negatif
     */
    // Setter dengan validasi: stok tidak boleh negatif
    public void setJumlahStok(double jumlahStok) {
        if (jumlahStok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif!");
        }
        this.jumlahStok = jumlahStok;
    }

    /**
     * Mengambil batas minimum stok bahan baku.
     *
     * @return batas minimum stok
     */
    public double getStokMinimum() {
        return this.stokMinimum;
    }

     /**
     * Mengubah batas minimum stok.
     *
     * @param stokMinimum batas minimum baru
     * @throws IllegalArgumentException jika stok minimum negatif
     */
    public void setStokMinimum(double stokMinimum) {
        if (stokMinimum < 0) {
            throw new IllegalArgumentException("Stok minimum tidak boleh negatif!");
        }
        this.stokMinimum = stokMinimum;
    }

    /**
     * Menambahkan jumlah stok bahan baku.
     *
     * @param jumlah jumlah stok yang ditambahkan
     * @throws IllegalArgumentException jika jumlah tidak lebih dari nol
     */
    // Stok masuk
    @Override
    public void tambahStok(double jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah stok masuk harus lebih dari 0!");
        }
        this.jumlahStok += jumlah;
    }

     /**
     * Mengurangi jumlah stok bahan baku.
     *
     * @param jumlah jumlah stok yang dikurangi
     * @throws IllegalArgumentException jika jumlah tidak lebih dari nol
     * @throws StokTidakCukupException jika stok tidak mencukupi
     */
    // Stok keluar, kalau tidak cukup lempar exception
    @Override
    public void kurangiStok(double jumlah) throws StokTidakCukupException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah stok keluar harus lebih dari 0!");
        }
        if (jumlah > this.jumlahStok) {
            throw new StokTidakCukupException("Stok " + getNama() + " tidak cukup! Sisa: "
                    + this.jumlahStok + " " + this.satuan);
        }
        this.jumlahStok -= jumlah;
    }

    /**
     * Memeriksa apakah jumlah stok sudah mencapai batas minimum.
     *
     * @return true jika stok menipis, false jika masih mencukupi
     */
    @Override
    public boolean isStokMenipis() {
        return this.jumlahStok <= this.stokMinimum;
    }

    /**
     * Mengambil jenis produk.
     *
     * @return jenis produk, yaitu Bahan Baku
     */
    @Override
    public String getJenis() {
        return "Bahan Baku";
    }

    /**
     * Menghasilkan informasi bahan baku beserta jumlah stoknya.
     *
     * @return informasi bahan baku dan status stok
     */
    // Method Overriding: menambah info milik Produk
    @Override
    public String getInfo() {
        String info = super.getInfo() + String.format(" | Stok: %.1f %s (min %.1f)", jumlahStok, satuan, stokMinimum);
        if (isStokMenipis()) {
            info = info + " [MENIPIS]";
        }
        return info;
    }
}
