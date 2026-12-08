package com.mycompany.sushilaww.view;

import com.mycompany.sushilaww.model.BahanBaku;
import com.mycompany.sushilaww.model.ItemResep;
import com.mycompany.sushilaww.model.LaporanPenjualan;
import com.mycompany.sushilaww.model.Menu;
import com.mycompany.sushilaww.controller.MenuController;
import com.mycompany.sushilaww.model.Produk;
import com.mycompany.sushilaww.controller.StokController;
import com.mycompany.sushilaww.model.StokTidakCukupException;
import com.mycompany.sushilaww.model.SushiLawwData;
import com.mycompany.sushilaww.model.Transaksi;
import com.mycompany.sushilaww.controller.TransaksiController;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Class utama aplikasi SushiLaww berbasis JavaFX.
 * Mengatur tampilan dan interaksi pengguna dengan fitur aplikasi.
 */
public class SushiLawwApp extends Application {

    // Satu Scene dipakai terus, yang diganti cuma isinya (root)
    private Scene scene;
    private MenuController menuController;
    private TransaksiController transaksiController;
    private StokController stokController;
    // Transaksi yang sedang diisi di halaman Transaksi
    private Transaksi transaksiAktif = new Transaksi();

    // Resep sementara di halaman Daftar Menu sebelum menu disimpan
    private ArrayList<BahanBaku> resepBahan = new ArrayList<>();
    private ArrayList<Double> resepTakaran = new ArrayList<>(); // wrapper class Double (Pert. 10)

    // Array pilihan satuan (Pert. 2)
    private String[] daftarSatuan = {"gram", "kg", "lembar", "ml", "pcs"};
    private static final double LEBAR_JENDELA = 900;
    private static final double TINGGI_JENDELA = 620;
    private static final int MIN_PORSI = 1;
private static final int MAX_PORSI = 100;
    
    /**
 * Menginisialisasi data, controller, dan tampilan awal aplikasi.
 *
 * @param stage jendela utama aplikasi
 */
    @Override
    public void start(Stage stage) {
        SushiLawwData.inisialisasi();
        transaksiController = new TransaksiController(
        SushiLawwData.kasir,
        SushiLawwData.laporan
        );
        
        stokController = new StokController();
        menuController = new MenuController();
        
        scene = new Scene(
        buatHalamanAwal(),
        LEBAR_JENDELA,
        TINGGI_JENDELA
        );
        
        stage.setTitle("SushiLaww - Aplikasi Restoran");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    /**
 * Membuat halaman utama yang menampilkan menu navigasi aplikasi.
 *
 * @return tampilan halaman utama
 */
    // ===================== HALAMAN AWAL =====================
    private VBox buatHalamanAwal() {

        Label judul = new Label("SushiLaww");
        judul.setStyle(
            "-fx-font-size: 30px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #243B53;"
        );

        Label deskripsi = new Label("Sistem Pengelolaan Restoran Sushi");

        // Cek berapa bahan yang stoknya menipis
        int jumlahMenipis = 0;
        for (BahanBaku b : SushiLawwData.daftarBahan) {
            if (b.isStokMenipis()) {
                jumlahMenipis++;
            }
        }
        Label infoStok = new Label();
        if (jumlahMenipis > 0) {
            infoStok.setText("Perhatian: ada " + jumlahMenipis + " bahan baku yang stoknya menipis!");
            infoStok.setStyle("-fx-text-fill: red;");
        } else {
            infoStok.setText("Stok bahan baku aman.");
            infoStok.setStyle("-fx-text-fill: green;");
        }

        Button btnTransaksi = new Button("Transaksi");
        Button btnDaftarMenu = new Button("Daftar Menu");
        Button btnStokBahan = new Button("Stok Bahan");
        Button btnLaporan = new Button("Laporan Penjualan");
        btnTransaksi.setPrefWidth(200);
        btnDaftarMenu.setPrefWidth(200);
        btnStokBahan.setPrefWidth(200);
        btnLaporan.setPrefWidth(200);

        // Pindah halaman
        btnTransaksi.setOnAction(event -> scene.setRoot(buatHalamanTransaksi()));
        btnDaftarMenu.setOnAction(event -> scene.setRoot(buatHalamanDaftarMenu()));
        btnStokBahan.setOnAction(event -> scene.setRoot(buatHalamanStokBahan()));
        btnLaporan.setOnAction(event -> scene.setRoot(buatHalamanLaporan()));

        TextField inputNama = new TextField();
        inputNama.setPromptText("Nama menu / bahan, contoh: salmon");
        Button btnCari = new Button("Cari");

        btnCari.setOnAction(event -> {
            String keyword = inputNama.getText().trim();
            if (keyword.isEmpty()) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Masukkan nama dulu!");
                return;
            }
            ArrayList<Produk> hasil = SushiLawwData.cariProdukByNama(keyword);
            if (hasil.isEmpty()) {
                tampilkanAlert(AlertType.WARNING, "Tidak Ditemukan", "\"" + keyword + "\" tidak ditemukan.");
            } else {
                String teks = "";
                for (Produk p : hasil) {
                    teks = teks + "[" + p.getJenis() + "] " + p.getInfo() + "\n";
                }
                tampilkanAlert(AlertType.INFORMATION, "Hasil (" + hasil.size() + ")", teks);
            }
        });
        
                

        HBox barisCari = new HBox(10, inputNama, btnCari);
        barisCari.setAlignment(Pos.CENTER);

        VBox layout = new VBox(
            15,
            judul,
            deskripsi,
            infoStok,
            btnTransaksi,
            btnDaftarMenu,
            btnStokBahan,
            btnLaporan,
            new Label("Cari menu / bahan baku:"),
            barisCari
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));

        return layout;
    }

    /**
 * Membuat halaman untuk mengelola pesanan dan transaksi pelanggan.
 *
 * @return tampilan halaman transaksi
 */
    // ===================== HALAMAN TRANSAKSI =====================
    private VBox buatHalamanTransaksi() {

        Label judul = buatJudul("Transaksi Penjualan");

        // Form input pesanan
        ComboBox<Menu> pilihMenu = new ComboBox<>();
        pilihMenu.getItems().addAll(SushiLawwData.daftarMenu);
        pilihMenu.setPromptText("Pilih menu");
        pilihMenu.setPrefWidth(200);

        TextField inputJumlah = new TextField();
        inputJumlah.setPromptText("Contoh: 2");

        Label infoMenu = new Label("");
        infoMenu.setWrapText(true);
        infoMenu.setPrefWidth(350);

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(15);
        form.add(new Label("Menu:"), 0, 0);
        form.add(pilihMenu, 1, 0);
        form.add(new Label("Jumlah Porsi:"), 0, 1);
        form.add(inputJumlah, 1, 1);

        Button btnTambah = new Button("Tambah Pesanan");
        Button btnHapus = new Button("Hapus Pesanan Terakhir");
        Button btnSimpan = new Button("Simpan Transaksi");
        btnSimpan.setPrefWidth(200);
        btnSimpan.setStyle("-fx-font-weight: bold;");

        Label labelTotal = new Label();
        labelTotal.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // Area rincian pesanan dan kebutuhan bahan
        TextArea areaPesanan = buatTextArea(220);
        TextArea areaBahan = buatTextArea(150);

        perbaruiTransaksi(areaPesanan, areaBahan, labelTotal);

        // Tampilkan harga dan resep waktu menu dipilih
        pilihMenu.setOnAction(event -> {
            Menu m = pilihMenu.getValue();
            if (m != null) {
                infoMenu.setText(String.format("Harga: Rp %,.0f%nResep: %s", m.getHarga(), m.getTeksResep()));
            }
        });

        btnTambah.setOnAction(event -> {
            Menu menu = pilihMenu.getValue();
            String jumlahText = inputJumlah.getText().trim();

            if (menu == null || jumlahText.isEmpty()) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Pilih menu dan isi jumlah porsi!");
                return;
            }

            try {
                int porsi = Integer.parseInt(jumlahText);
                if (porsi < MIN_PORSI || porsi > MAX_PORSI) {
                    tampilkanAlert(
                            AlertType.WARNING,
                            "Peringatan",
                            "Jumlah porsi harus " + MIN_PORSI + " sampai " + MAX_PORSI + "!"
                    );
                    return;
                }
                transaksiController.tambahPesanan(transaksiAktif, menu, porsi);
                inputJumlah.clear();
                perbaruiTransaksi(areaPesanan, areaBahan, labelTotal);

            } catch (NumberFormatException e) {
                tampilkanAlert(AlertType.ERROR, "Kesalahan Input", "Jumlah porsi harus angka bulat!");
            }
        });

        btnHapus.setOnAction(event -> {
            transaksiController.hapusPesananTerakhir(transaksiAktif);
            perbaruiTransaksi(areaPesanan, areaBahan, labelTotal);
        });

        btnSimpan.setOnAction(event -> {
            try {
                // Stok dicek dulu, kalau cukup baru dikurangi otomatis
                transaksiController.simpanTransaksi(transaksiAktif);
                simpanData();
                tulisRiwayat(String.format("Transaksi #%d Rp %,.0f (stok dikurangi otomatis)",
                        transaksiAktif.getNomor(), transaksiAktif.getTotal()));

                tampilkanAlert(AlertType.INFORMATION, "Transaksi Berhasil",
                        transaksiAktif.getTeksStruk() + "\nKasir: " + SushiLawwData.kasir.getNama());

                // Siapkan transaksi baru
                transaksiAktif = new Transaksi();
                pilihMenu.setValue(null);
                infoMenu.setText("");
                perbaruiTransaksi(areaPesanan, areaBahan, labelTotal);

            } catch (StokTidakCukupException e) {
                tampilkanAlert(AlertType.ERROR, "Transaksi Gagal", e.getMessage() + "\n\nTransaksi tidak disimpan.");
            } catch (IllegalArgumentException e) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", e.getMessage());
            }
        });

        Button btnKembali = buatTombolKembali();

        VBox kiri = new VBox(15, form, infoMenu, btnTambah, btnHapus, labelTotal, btnSimpan);
        kiri.setPrefWidth(380);

        VBox kanan = new VBox(10, new Label("Rincian Pesanan:"), areaPesanan,
                new Label("Kebutuhan Bahan:"), areaBahan);
        kanan.setPrefWidth(450);

        HBox isi = new HBox(20, kiri, kanan);

        VBox layout = new VBox(15, judul, isi, btnKembali);
        layout.setPadding(new Insets(20));

        return layout;
    }

    /**
 * Memperbarui tampilan pesanan, kebutuhan bahan, dan total harga.
 *
 * @param areaPesanan area untuk menampilkan pesanan
 * @param areaBahan area untuk menampilkan kebutuhan bahan
 * @param labelTotal label untuk menampilkan total harga
 */
    // Menampilkan ulang rincian pesanan, kebutuhan bahan, dan total
    private void perbaruiTransaksi(TextArea areaPesanan, TextArea areaBahan, Label labelTotal) {
        if (transaksiAktif.getDaftarDetail().isEmpty()) {
            areaPesanan.setText("Belum ada pesanan.");
        } else {
            areaPesanan.setText(transaksiAktif.getTeksPesanan());
        }
        labelTotal.setText(String.format("Total: Rp %,.0f", transaksiAktif.getTotal()));

        HashMap<String, Double> kebutuhan = transaksiAktif.hitungKebutuhanBahan();
        String teks = "";
        for (String kode : kebutuhan.keySet()) {
            BahanBaku b = SushiLawwData.cariBahan(kode);
            String status = "OK";
            if (kebutuhan.get(kode) > b.getJumlahStok()) {
                status = "KURANG";
            }
            teks = teks + String.format("%-12s butuh %.1f, stok %.1f %s -> %s%n",
                    b.getNama(), kebutuhan.get(kode), b.getJumlahStok(), b.getSatuan(), status);
        }
        areaBahan.setText(teks);
    }

    /**
 * Membuat halaman untuk melihat dan mengelola daftar menu.
 *
 * @return tampilan halaman daftar menu
 */
    // ===================== HALAMAN DAFTAR MENU =====================
    private VBox buatHalamanDaftarMenu() {

        Label judul = buatJudul("Daftar Menu");

        resepBahan.clear();
        resepTakaran.clear();

        // Form input
        Label labelKode = new Label(SushiLawwData.buatKodeBaru("M"));
        TextField inputNama = new TextField();
        inputNama.setPromptText("Masukkan nama sushi");
        TextField inputHarga = new TextField();
        inputHarga.setPromptText("Contoh: 25000");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(15);
        form.add(new Label("Kode Menu:"), 0, 0);
        form.add(labelKode, 1, 0);
        form.add(new Label("Nama Menu:"), 0, 1);
        form.add(inputNama, 1, 1);
        form.add(new Label("Harga Menu:"), 0, 2);
        form.add(inputHarga, 1, 2);

        // Input resep per porsi
        ComboBox<BahanBaku> pilihBahan = new ComboBox<>();
        pilihBahan.getItems().addAll(SushiLawwData.daftarBahan);
        pilihBahan.setPromptText("Pilih bahan");
        TextField inputTakaran = new TextField();
        inputTakaran.setPromptText("Takaran");
        inputTakaran.setPrefWidth(80);
        Button btnTambahBahan = new Button("Tambah Bahan");

        HBox barisResep = new HBox(10, pilihBahan, inputTakaran, btnTambahBahan);

        TextArea areaResep = buatTextArea(90);
        areaResep.setText("Resep masih kosong.");

        btnTambahBahan.setOnAction(event -> {
            BahanBaku bahan = pilihBahan.getValue();
            String takaranText = inputTakaran.getText().trim();

            if (bahan == null || takaranText.isEmpty()) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Pilih bahan dan isi takarannya!");
                return;
            }
            try {
                double takaran = Double.parseDouble(takaranText);
                if (takaran <= 0) {
                    tampilkanAlert(AlertType.WARNING, "Peringatan", "Takaran harus lebih dari 0!");
                    return;
                }
                resepBahan.add(bahan);
                resepTakaran.add(takaran);

                String teks = "";
                for (int i = 0; i < resepBahan.size(); i++) {
                    teks = teks + (i + 1) + ". " + resepBahan.get(i).getNama() + " "
                            + resepTakaran.get(i) + " " + resepBahan.get(i).getSatuan() + "\n";
                }
                areaResep.setText(teks);
                inputTakaran.clear();

            } catch (NumberFormatException e) {
                tampilkanAlert(AlertType.ERROR, "Kesalahan Input", "Takaran harus angka! (desimal pakai titik)");
            }
        });

        // Tombol simpan
        Button btnSimpan = new Button("Simpan Menu");

        // Event handling menggunakan setOnAction
        btnSimpan.setOnAction(event -> {

            String nama = inputNama.getText().trim();
            String hargaText = inputHarga.getText().trim();

            // Validasi kolom kosong
            if (nama.isEmpty() || hargaText.isEmpty()) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Nama menu dan harga wajib diisi!");
                return;
            }

            // Validasi harga hanya angka, supaya 25.000 tidak terbaca 25
            if (!hargaText.matches("\\d+")) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Harga hanya boleh angka tanpa titik! Contoh: 25000");
                return;
            }

            if (resepBahan.isEmpty()) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Resep menu belum diisi!");
                return;
            }

            // Validasi format angka menggunakan try-catch
            try {
                double harga = Double.parseDouble(hargaText);

                // Buat objek Menu baru lalu masukkan resepnya
                Menu menuBaru = new Menu(labelKode.getText(), nama, harga);
                for (int i = 0; i < resepBahan.size(); i++) {
                    menuBaru.tambahBahan(resepBahan.get(i), resepTakaran.get(i));
                }
                menuController.tambahMenu(menuBaru);
                simpanData();

                tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                        "Menu " + nama + " berhasil disimpan!\nResep: " + menuBaru.getTeksResep());

                // Muat ulang halaman supaya form kosong lagi
                scene.setRoot(buatHalamanDaftarMenu());

            } catch (NumberFormatException e) {
                tampilkanAlert(AlertType.ERROR, "Kesalahan Input", "Harga tidak valid!");
            } catch (IllegalArgumentException e) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", e.getMessage());
            }
        });

        Button btnReset = new Button("Reset");
        btnReset.setOnAction(event -> scene.setRoot(buatHalamanDaftarMenu()));

        // Hapus menu
        ComboBox<Menu> pilihHapus = new ComboBox<>();
        pilihHapus.getItems().addAll(SushiLawwData.daftarMenu);
        pilihHapus.setPromptText("Pilih menu");
        Button btnHapus = new Button("Hapus Menu");

        btnHapus.setOnAction(event -> {
            Menu menu = pilihHapus.getValue();
            if (menu == null) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Pilih menu yang mau dihapus!");
                return;
            }
            if (konfirmasi("Yakin mau hapus menu " + menu.getNama() + "?")) {
                menuController.hapusMenu(menu);
                simpanData();
                scene.setRoot(buatHalamanDaftarMenu());
            }
        });

        // Area untuk menampilkan data menu
        TextArea areaMenu = buatTextArea(430);
        String teksMenu = "===== DAFTAR MENU SUSHILAWW =====\n\n";
        for (Menu menu : SushiLawwData.daftarMenu) {
            teksMenu = teksMenu + "Kode  : " + menu.getKode() + "\n";
            teksMenu = teksMenu + "Nama  : " + menu.getNama() + "\n";
            teksMenu = teksMenu + String.format("Harga : Rp %,.0f%n", menu.getHarga());
            teksMenu = teksMenu + "Resep per porsi:\n";
            for (ItemResep item : menu.getResep()) {
                teksMenu = teksMenu + "  - " + item + "\n";
            }
            teksMenu = teksMenu + "------------------------------\n";
        }
        areaMenu.setText(teksMenu);

        Button btnKembali = buatTombolKembali();

        HBox tombol = new HBox(10, btnSimpan, btnReset);
        HBox barisHapus = new HBox(10, pilihHapus, btnHapus);

        VBox kiri = new VBox(12,
            new Label("FORM TAMBAH MENU"),
            form,
            new Label("Resep per 1 porsi:"),
            barisResep,
            areaResep,
            tombol,
            new Label("HAPUS MENU"),
            barisHapus
        );
        kiri.setPrefWidth(400);

        VBox kanan = new VBox(10, new Label("Daftar Menu:"), areaMenu);
        kanan.setPrefWidth(430);

        HBox isi = new HBox(20, kiri, kanan);

        VBox layout = new VBox(15, judul, isi, btnKembali);
        layout.setPadding(new Insets(20));

        return layout;
    }

    /**
 * Membuat halaman untuk mengelola dan memantau stok bahan baku.
 *
 * @return tampilan halaman stok bahan
 */
    // ===================== HALAMAN STOK BAHAN =====================
    private VBox buatHalamanStokBahan() {

        Label judul = buatJudul("Stok Bahan Baku");

        // ---------- Form data bahan (tambah, ubah, hapus) ----------
        ComboBox<BahanBaku> pilihBahan = new ComboBox<>();
        pilihBahan.getItems().addAll(SushiLawwData.daftarBahan);
        pilihBahan.setPromptText("Pilih untuk ubah/hapus");
        pilihBahan.setPrefWidth(220);

        Label labelKode = new Label(SushiLawwData.buatKodeBaru("B"));
        TextField inputNama = new TextField();
        inputNama.setPromptText("Contoh: Nori");
        ComboBox<String> pilihSatuan = new ComboBox<>();
        pilihSatuan.getItems().addAll(daftarSatuan);
        pilihSatuan.setPromptText("Pilih satuan");
        TextField inputStok = new TextField();
        inputStok.setPromptText("Contoh: 2000");
        TextField inputMinimum = new TextField();
        inputMinimum.setPromptText("Boleh kosong");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.add(new Label("Pilih Bahan:"), 0, 0);
        form.add(pilihBahan, 1, 0);
        form.add(new Label("Kode:"), 0, 1);
        form.add(labelKode, 1, 1);
        form.add(new Label("Nama Bahan:"), 0, 2);
        form.add(inputNama, 1, 2);
        form.add(new Label("Satuan:"), 0, 3);
        form.add(pilihSatuan, 1, 3);
        form.add(new Label("Jumlah Stok:"), 0, 4);
        form.add(inputStok, 1, 4);
        form.add(new Label("Stok Minimum:"), 0, 5);
        form.add(inputMinimum, 1, 5);

        // Kalau bahan dipilih, isi form dengan datanya
        pilihBahan.setOnAction(event -> {
            BahanBaku b = pilihBahan.getValue();
            if (b != null) {
                labelKode.setText(b.getKode());
                inputNama.setText(b.getNama());
                pilihSatuan.setValue(b.getSatuan());
                inputStok.setText(String.valueOf(b.getJumlahStok()));
                inputMinimum.setText(String.valueOf(b.getStokMinimum()));
            }
        });

        Button btnTambah = new Button("Tambah");
        Button btnUbah = new Button("Ubah");
        Button btnHapus = new Button("Hapus");
        Button btnReset = new Button("Reset");

        btnTambah.setOnAction(event -> {
            String nama = inputNama.getText().trim();
            String satuan = pilihSatuan.getValue();
            String stokText = inputStok.getText().trim();
            String minimumText = inputMinimum.getText().trim();

            if (nama.isEmpty() || satuan == null || stokText.isEmpty()) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Nama, satuan, dan jumlah stok wajib diisi!");
                return;
            }
            for (BahanBaku b : SushiLawwData.daftarBahan) {
                if (b.getNama().equalsIgnoreCase(nama)) {
                    tampilkanAlert(AlertType.WARNING, "Peringatan", "Bahan " + nama + " sudah ada!");
                    return;
                }
            }
 
            try {
                double stok = Double.parseDouble(stokText);
                Double minimum = minimumText.isEmpty()
                        ? null : Double.parseDouble(minimumText);

                BahanBaku baru = stokController.tambahBahan(
                        SushiLawwData.buatKodeBaru("B"),
                        nama,
                        satuan,
                        stok,
                        minimum
                );
                simpanData();
                tulisRiwayat("Tambah bahan " + nama + ", stok awal " + stok + " " + satuan);

                tampilkanAlert(AlertType.INFORMATION, "Berhasil", "Bahan " + nama + " berhasil ditambahkan!");
                scene.setRoot(buatHalamanStokBahan());

            } catch (NumberFormatException e) {
                tampilkanAlert(AlertType.ERROR, "Kesalahan Input", "Stok harus angka! (desimal pakai titik)");
            } catch (IllegalArgumentException e) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", e.getMessage());
            }
        });

        btnUbah.setOnAction(event -> {
            BahanBaku bahan = pilihBahan.getValue();
            if (bahan == null) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Pilih bahan yang mau diubah!");
                return;
            }
            String nama = inputNama.getText().trim();
            if (nama.isEmpty() || pilihSatuan.getValue() == null || inputStok.getText().trim().isEmpty()) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Nama, satuan, dan jumlah stok wajib diisi!");
                return;
            }

            try {
                double stok = Double.parseDouble(inputStok.getText().trim());
                double minimum = Double.parseDouble(inputMinimum.getText().trim());

                // Ubah lewat setter supaya kena validasi (Encapsulation)
                stokController.ubahBahan(
                        bahan,
                        nama,
                        pilihSatuan.getValue(),
                        stok,
                        minimum
                );
                simpanData();
                tulisRiwayat("Ubah data " + nama + ", stok jadi " + stok + " " + bahan.getSatuan());

                tampilkanAlert(AlertType.INFORMATION, "Berhasil", "Data " + nama + " berhasil diubah!");
                scene.setRoot(buatHalamanStokBahan());

            } catch (NumberFormatException e) {
                tampilkanAlert(AlertType.ERROR, "Kesalahan Input", "Stok dan stok minimum harus angka!");
            } catch (IllegalArgumentException e) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", e.getMessage());
            }
        });

        
        btnHapus.setOnAction(event -> {
            BahanBaku bahan = pilihBahan.getValue();

            if (bahan == null) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Pilih bahan yang mau dihapus!");
                return;
            }

            if (konfirmasi("Yakin mau hapus bahan " + bahan.getNama() + "?")) {
                boolean berhasil = stokController.hapusBahan(bahan);

                if (!berhasil) {
                    tampilkanAlert(
                            AlertType.WARNING,
                            "Tidak Bisa Dihapus",
                            bahan.getNama() + " masih digunakan dalam resep menu!"
                    );
                    return;
                }

                simpanData();
                tulisRiwayat("Hapus bahan " + bahan.getNama());
                scene.setRoot(buatHalamanStokBahan());
            }
        });


        btnReset.setOnAction(event -> scene.setRoot(buatHalamanStokBahan()));

        HBox tombolBahan = new HBox(10, btnTambah, btnUbah, btnHapus, btnReset);

        // ---------- Stok masuk / keluar ----------
        ComboBox<BahanBaku> pilihBahanStok = new ComboBox<>();
        pilihBahanStok.getItems().addAll(SushiLawwData.daftarBahan);
        pilihBahanStok.setPromptText("Pilih bahan");
        TextField inputJumlah = new TextField();
        inputJumlah.setPromptText("Jumlah");
        inputJumlah.setPrefWidth(100);

        RadioButton rbMasuk = new RadioButton("Stok Masuk");
        RadioButton rbKeluar = new RadioButton("Stok Keluar");
        ToggleGroup grup = new ToggleGroup();
        rbMasuk.setToggleGroup(grup);
        rbKeluar.setToggleGroup(grup);
        rbMasuk.setSelected(true);

        Button btnCatat = new Button("Catat Stok");

        HBox barisStok = new HBox(10, pilihBahanStok, inputJumlah);
        HBox barisRadio = new HBox(15, rbMasuk, rbKeluar, btnCatat);

        // ---------- Daftar stok ----------
        CheckBox cekMenipis = new CheckBox("Tampilkan yang menipis saja");
        TextArea areaStok = buatTextArea(400);
        areaStok.setText(teksDaftarStok(false));

        cekMenipis.setOnAction(event -> areaStok.setText(teksDaftarStok(cekMenipis.isSelected())));

        btnCatat.setOnAction(event -> {
            BahanBaku bahan = pilihBahanStok.getValue();
            String jumlahText = inputJumlah.getText().trim();

            if (bahan == null || jumlahText.isEmpty()) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Pilih bahan dan isi jumlahnya!");
                return;
            }

            try {
                double jumlah = Double.parseDouble(jumlahText);
                
                if (jumlah <= 0) {
                    throw new IllegalArgumentException(
                        "Jumlah harus lebih besar dari 0!"
                    );
                }
                
                double stokLama = bahan.getJumlahStok();

                if (rbMasuk.isSelected()) {
                    stokController.tambahStok(bahan,jumlah);
                    tulisRiwayat("Stok masuk " + bahan.getNama() + " " + jumlah + " " + bahan.getSatuan()
                            + " (" + stokLama + " -> " + bahan.getJumlahStok() + ")");
                } else {
                    stokController.kurangiStok(bahan,jumlah);
                    tulisRiwayat("Stok keluar " + bahan.getNama() + " " + jumlah + " " + bahan.getSatuan()
                            + " (" + stokLama + " -> " + bahan.getJumlahStok() + ")");
                }
                simpanData();

                tampilkanAlert(AlertType.INFORMATION, "Berhasil", "Stok " + bahan.getNama() + " sekarang: "
                        + bahan.getJumlahStok() + " " + bahan.getSatuan());
                inputJumlah.clear();
                areaStok.setText(teksDaftarStok(cekMenipis.isSelected()));

            } catch (StokTidakCukupException e) {
                tampilkanAlert(AlertType.ERROR, "Stok Tidak Cukup", e.getMessage());
            } catch (NumberFormatException e) {
                tampilkanAlert(AlertType.ERROR, "Kesalahan Input", "Jumlah harus angka!");
            } catch (IllegalArgumentException e) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", e.getMessage());
            }
        });

        Button btnDaftar = new Button("Lihat Daftar Stok");
        btnDaftar.setOnAction(event -> areaStok.setText(teksDaftarStok(cekMenipis.isSelected())));

        Button btnRiwayat = new Button("Lihat Riwayat Stok");
        btnRiwayat.setOnAction(event -> {
            try {
                areaStok.setText("===== RIWAYAT STOK =====\n" + SushiLawwData.bacaRiwayat());
            } catch (FileNotFoundException e) {
                areaStok.setText("Belum ada riwayat stok.");
            }
        });

        Button btnKembali = buatTombolKembali();

        VBox kiri = new VBox(10,
            new Label("DATA BAHAN BAKU"),
            form,
            tombolBahan,
            new Label("STOK MASUK / KELUAR"),
            barisStok,
            barisRadio
        );
        kiri.setPrefWidth(400);

        VBox kanan = new VBox(10, cekMenipis, areaStok, new HBox(10, btnDaftar, btnRiwayat));
        kanan.setPrefWidth(430);

        HBox isi = new HBox(20, kiri, kanan);

        VBox layout = new VBox(15, judul, isi, btnKembali);
        layout.setPadding(new Insets(20));

        return layout;
    }

    private String teksDaftarStok(boolean hanyaMenipis) {
        String teks = "===== STOK BAHAN BAKU =====\n";
        for (BahanBaku b : SushiLawwData.daftarBahan) {
            if (hanyaMenipis && !b.isStokMenipis()) {
                continue; // lewati yang stoknya aman
            }
            teks = teks + b.getInfo() + "\n";
        }
        return teks;
    }

    /**
 * Membuat halaman laporan penjualan dan rekap pendapatan.
 *
 * @return tampilan halaman laporan
 */
    // ===================== HALAMAN LAPORAN =====================
    private VBox buatHalamanLaporan() {

        Label judul = buatJudul("Laporan Penjualan");

        LaporanPenjualan laporan = SushiLawwData.laporan;

        Label labelJumlah = new Label("Jumlah Transaksi : " + laporan.getDaftarTransaksi().size());
        Label labelPendapatan = new Label(String.format("Total Pendapatan : Rp %,.0f", laporan.getTotalPendapatan()));
        labelJumlah.setStyle("-fx-font-size: 16px;");
        labelPendapatan.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        ComboBox<String> pilihTanggal = new ComboBox<>();
        pilihTanggal.getItems().addAll(laporan.getDaftarTanggal());
        pilihTanggal.setPromptText("Pilih tanggal");

        Button btnHarian = new Button("Laporan Harian");
        Button btnRekap = new Button("Rekap Semua");
        Button btnSimpanFile = new Button("Simpan ke File");

        TextArea areaLaporan = buatTextArea(380);
        if (laporan.getDaftarTransaksi().isEmpty()) {
            areaLaporan.setText("Belum ada transaksi.");
        } else {
            areaLaporan.setText(laporan.buatRekapSemua());
        }

        btnHarian.setOnAction(event -> {
            String tanggal = pilihTanggal.getValue();
            if (tanggal == null) {
                tampilkanAlert(AlertType.WARNING, "Peringatan", "Pilih tanggal dulu!");
                return;
            }
            areaLaporan.setText(laporan.buatLaporanHarian(tanggal));
        });

        btnRekap.setOnAction(event -> areaLaporan.setText(laporan.buatRekapSemua()));

        btnSimpanFile.setOnAction(event -> {
            try {
                SushiLawwData.simpanLaporanKeFile(areaLaporan.getText());
                tampilkanAlert(AlertType.INFORMATION, "Berhasil", "Laporan disimpan ke file laporan_penjualan.txt");
            } catch (IOException e) {
                tampilkanAlert(AlertType.ERROR, "Gagal", "Laporan gagal disimpan: " + e.getMessage());
            } finally {
                System.out.println("Proses simpan laporan selesai.");
            }
        });

        HBox barisTombol = new HBox(10, pilihTanggal, btnHarian, btnRekap, btnSimpanFile);

        Button btnKembali = buatTombolKembali();

        VBox layout = new VBox(15, judul, labelJumlah, labelPendapatan, barisTombol, areaLaporan, btnKembali);
        layout.setPadding(new Insets(20));

        return layout;
    }

    // ===================== METHOD BANTUAN =====================

    private Label buatJudul(String teks) {
        Label judul = new Label(teks);
        judul.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #243B53;"
        );
        return judul;
    }

    private TextArea buatTextArea(double tinggi) {
        TextArea area = new TextArea();
        area.setEditable(false);
        area.setWrapText(true);
        area.setPrefHeight(tinggi);
        area.setStyle("-fx-font-family: 'Monospaced';");
        return area;
    }

    private Button buatTombolKembali() {
        Button btnKembali = new Button("Kembali");
        btnKembali.setOnAction(event -> scene.setRoot(buatHalamanAwal()));
        return btnKembali;
    }

    /**
 * Menampilkan pesan informasi, peringatan, atau kesalahan.
 *
 * @param tipe jenis pesan
 * @param judul judul pesan
 * @param pesan isi pesan
 */
    // Helper method untuk menampilkan Alert (Pert. 12)
    private void tampilkanAlert(AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    /**
 * Menampilkan dialog konfirmasi kepada pengguna.
 *
 * @param pesan pesan konfirmasi
 * @return true jika pengguna memilih OK
 */
    // Alert konfirmasi, hasilnya true kalau user klik OK
    private boolean konfirmasi(String pesan) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Konfirmasi");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
        return alert.getResult() == ButtonType.OK;
    }

    private void simpanData() {
        try {
            SushiLawwData.simpanData();
        } catch (IOException e) {
            tampilkanAlert(AlertType.ERROR, "Gagal", "Data gagal disimpan ke file!");
        }
    }

    private void tulisRiwayat(String isi) {
        try {
            SushiLawwData.tulisRiwayat(isi);
        } catch (IOException e) {
            System.out.println("Gagal menulis riwayat: " + e.getMessage());
        }
    }

    /**
 * Titik awal untuk menjalankan aplikasi SushiLaww.
 *
 * @param args argumen program
 */
    public static void main(String[] args) {
        launch(args);
    }
}
