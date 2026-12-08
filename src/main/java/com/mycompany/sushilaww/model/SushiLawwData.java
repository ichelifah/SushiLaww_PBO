package com.mycompany.sushilaww.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Menyimpan dan mengelola data bersama aplikasi SushiLaww,
 * termasuk bahan baku, menu, kasir, dan laporan penjualan.
 */
// Tempat menyimpan data yang dipakai bersama oleh GUI dan console
public class SushiLawwData {

    public static ArrayList<BahanBaku> daftarBahan = new ArrayList<>();
    public static ArrayList<Menu> daftarMenu = new ArrayList<>();
    public static LaporanPenjualan laporan = new LaporanPenjualan();
    public static Kasir kasir = new Kasir("Admin");

    /**
 * Memuat data tersimpan atau membuat data awal jika belum tersedia.
 */
    // Mencegah data awal dibuat berulang kali
    public static void inisialisasi() {
        if (!daftarMenu.isEmpty()) {
            return;
        }
        // Kalau file data belum ada / gagal dibaca, pakai data awal
        if (!muatData()) {
            isiDataAwal();
        }
    }

    /**
 * Mengisi aplikasi dengan data awal bahan baku dan menu.
 */
    public static void isiDataAwal() {
        BahanBaku nasi = new BahanBaku("B01", "Nasi Sushi", "gram", 5000, 1000);
        BahanBaku nori = new BahanBaku("B02", "Nori", "lembar", 100, 20);
        BahanBaku salmon = new BahanBaku("B03", "Salmon", "gram", 2000, 300);
        BahanBaku tuna = new BahanBaku("B04", "Tuna", "gram", 1500, 300);
        BahanBaku timun = new BahanBaku("B05", "Timun", "gram", 1000);

        daftarBahan.add(nasi);
        daftarBahan.add(nori);
        daftarBahan.add(salmon);
        daftarBahan.add(tuna);
        daftarBahan.add(timun);

        Menu salmonRoll = new Menu("M01", "Salmon Roll", 25000);
        salmonRoll.tambahBahan(nasi, 80);
        salmonRoll.tambahBahan(nori, 1);
        salmonRoll.tambahBahan(salmon, 30);

        Menu tunaRoll = new Menu("M02", "Tuna Roll", 23000);
        tunaRoll.tambahBahan(nasi, 80);
        tunaRoll.tambahBahan(nori, 1);
        tunaRoll.tambahBahan(tuna, 30);

        Menu kappaMaki = new Menu("M03", "Kappa Maki", 15000);
        kappaMaki.tambahBahan(nasi, 60);
        kappaMaki.tambahBahan(nori, 1);
        kappaMaki.tambahBahan(timun, 25);

        daftarMenu.add(salmonRoll);
        daftarMenu.add(tunaRoll);
        daftarMenu.add(kappaMaki);
    }

    /**
 * Mencari bahan baku berdasarkan kode.
 *
 * @param kode kode bahan baku
 * @return bahan baku yang ditemukan atau null
 */
    public static BahanBaku cariBahan(String kode) {
        for (BahanBaku b : daftarBahan) {
            if (b.getKode().equals(kode)) {
                return b;
            }
        }
        return null;
    }
    
    public static ArrayList<Produk> cariProdukByNama(String keyword) {
    ArrayList<Produk> hasil = new ArrayList<>();
    String k = keyword.toLowerCase();
    for (Menu m : daftarMenu) {
        if (m.getNama().toLowerCase().contains(k)) {
            hasil.add(m);
        }
    }
    for (BahanBaku b : daftarBahan) {
        if (b.getNama().toLowerCase().contains(k)) {
            hasil.add(b);
        }
    }
    return hasil;
}
    
   /**
 * Mencari menu atau bahan baku berdasarkan kode produk.
 *
 * @param kode kode produk
 * @return produk yang ditemukan atau null
 */
    // Hasilnya bisa Menu atau BahanBaku, tipe datanya Produk (Polymorphism, Pert. 7)
    public static Produk cariProduk(String kode) {
        for (Menu m : daftarMenu) {
            if (m.getKode().equalsIgnoreCase(kode)) {
                return m;
            }
        }
        for (BahanBaku b : daftarBahan) {
            if (b.getKode().equalsIgnoreCase(kode)) {
                return b;
            }
        }
        return null;
    }

    
    /**
 * Membuat kode produk baru berdasarkan kode terbesar yang tersedia.
 *
 * @param huruf awalan kode produk
 * @return kode baru
 */
    // Kode baru = nomor kode terbesar + 1, biar tidak bentrok kalau ada data yang dihapus
    public static String buatKodeBaru(String huruf) {
        int terbesar = 0;
        ArrayList<Produk> semua = new ArrayList<>();
        semua.addAll(daftarMenu);
        semua.addAll(daftarBahan);
        for (Produk p : semua) {
            if (p.getKode().startsWith(huruf)) {
                int nomor = Integer.parseInt(p.getKode().substring(1));
                if (nomor > terbesar) {
                    terbesar = nomor;
                }
            }
        }
        return String.format("%s%02d", huruf, terbesar + 1);
    }

    // ================= FILE I/O (Pert. 11) =================

    /**
 * Menyimpan data bahan, menu, dan laporan menggunakan serialization.
 *
 * @throws IOException jika terjadi kesalahan saat menyimpan data
 */
    // Serialization: simpan objek ke file .dat
    public static void simpanData() throws IOException {
        FileOutputStream fileKeluar = new FileOutputStream("sushilaww_data.dat");
        ObjectOutputStream mesinPembeku = new ObjectOutputStream(fileKeluar);
        mesinPembeku.writeObject(daftarBahan);
        mesinPembeku.writeObject(daftarMenu);
        mesinPembeku.writeObject(laporan);
        mesinPembeku.close();
    }

    /**
 * Membaca data tersimpan menggunakan deserialization.
 *
 * @return true jika data berhasil dimuat, false jika gagal
 */
    // Deserialization: baca lagi objek dari file .dat
    public static boolean muatData() {
        try {
            FileInputStream fileMasuk = new FileInputStream("sushilaww_data.dat");
            ObjectInputStream mesinPembangkit = new ObjectInputStream(fileMasuk);
            daftarBahan = (ArrayList<BahanBaku>) mesinPembangkit.readObject();
            daftarMenu = (ArrayList<Menu>) mesinPembangkit.readObject();
            laporan = (LaporanPenjualan) mesinPembangkit.readObject();
            mesinPembangkit.close();

            // variabel static tidak ikut tersimpan, jadi diatur lagi
            Transaksi.totalTransaksi = laporan.getDaftarTransaksi().size();
            return true;
        } catch (Exception e) {
            System.out.println("Data belum ada, memakai data awal.");
            daftarBahan = new ArrayList<>();
            daftarMenu = new ArrayList<>();
            laporan = new LaporanPenjualan();
            return false;
        }
    }

    /**
 * Menambahkan catatan perubahan stok ke file riwayat.
 *
 * @param isi informasi perubahan stok
 * @throws IOException jika terjadi kesalahan penulisan file
 */
    // Menulis riwayat stok ke file teks (true = ditambah di bawah, bukan ditimpa)
    public static void tulisRiwayat(String isi) throws IOException {
        FileWriter pipaTulis = new FileWriter("riwayat_stok.txt", true);
        pipaTulis.write(LocalDate.now() + " | " + isi + "\n");
        pipaTulis.close();
    }

    /**
 * Membaca seluruh isi riwayat perubahan stok.
 *
 * @return isi riwayat stok
 * @throws FileNotFoundException jika file riwayat tidak ditemukan
 */
    // Membaca file teks baris per baris pakai Scanner
    public static String bacaRiwayat() throws FileNotFoundException {
        File file = new File("riwayat_stok.txt");
        Scanner mesinBaca = new Scanner(file);
        String isi = "";
        while (mesinBaca.hasNextLine()) {
            isi = isi + mesinBaca.nextLine() + "\n";
        }
        mesinBaca.close();
        return isi;
    }

    /**
 * Menyimpan isi laporan penjualan ke file teks.
 *
 * @param isi teks laporan yang akan disimpan
 * @throws IOException jika terjadi kesalahan penulisan file
 */
    public static void simpanLaporanKeFile(String isi) throws IOException {
        FileWriter pipaTulis = new FileWriter("laporan_penjualan.txt");
        pipaTulis.write(isi);
        pipaTulis.close();
    }
}
