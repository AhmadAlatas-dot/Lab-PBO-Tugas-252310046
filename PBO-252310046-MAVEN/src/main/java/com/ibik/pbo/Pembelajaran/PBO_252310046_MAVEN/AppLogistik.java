package com.ibik.pbo.Pembelajaran.PBO_252310046_MAVEN;

import java.util.ArrayList;
import java.util.Locale;
import javax.swing.JOptionPane;

public class AppLogistik {

    static final int HARGA_BERAT = 5000;
    static final int HARGA_JARAK = 8000;
    
    static ArrayList<ArrayList<String>> pesanan = new ArrayList<ArrayList<String>>();

    public static void main(String[] args) {
        boolean jalan = true;
        while (jalan) {
            String menu = JOptionPane.showInputDialog(null,
                    "=== PT. XYZ JASA LOGISTIK ===\n"
                    + "1. Input Pesanan\n"
                    + "2. Tracking Pesanan\n"
                    + "3. Keluar\n\n"
                    + "Masukan pilihan menu:",
                    "Menu Utama", JOptionPane.QUESTION_MESSAGE);

            if (menu == null) {

                if (konfirmasiKeluar()) {
                    jalan = false;
                }
            } else if (menu.trim().equals("1")) {
                inputPesanan();
            } else if (menu.trim().equals("2")) {
                trackingPesanan();
            } else if (menu.trim().equals("3")) {
                jalan = false;
            } else {
                JOptionPane.showMessageDialog(null, "Menu yang anda masukan salah",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        JOptionPane.showMessageDialog(null, "Terimakasih telah menggunakan jasa kami");
    }

    static void inputPesanan() {
        Integer berat = inputAngka("Masukan berat barang (gram):", "Input Berat");
        if (berat == null) {
            return;
        }

        Integer jarak = inputAngka("Masukan jarak tempuh (km):", "Input Jarak");
        if (jarak == null) {
            return;
        }

        int kelipatanBerat = (berat + 99) / 100;
        int kelipatanJarak = (jarak + 9) / 10;
        int biayaBerat = kelipatanBerat * HARGA_BERAT;
        int biayaJarak = kelipatanJarak * HARGA_JARAK;
        int total = biayaBerat + biayaJarak;

        String resi = "RESI" + String.format("%04d", pesanan.size() + 1);

        ArrayList<String> data = new ArrayList<String>();
        data.add(resi);
        data.add(berat + " gr");
        data.add(jarak + " km");
        data.add(formatRupiah(total));
        data.add("Barang sedang diproses");
        pesanan.add(data);

        JOptionPane.showMessageDialog(null,
                "Pesanan berhasil dibuat\n\n"
                + "Nomor Resi : " + resi + "\n"
                + "Berat      : " + berat + " gr (" + kelipatanBerat + " x "
                + formatRupiah(HARGA_BERAT) + " = " + formatRupiah(biayaBerat) + ")\n"
                + "Jarak      : " + jarak + " km (" + kelipatanJarak + " x "
                + formatRupiah(HARGA_JARAK) + " = " + formatRupiah(biayaJarak) + ")\n"
                + "Total      : " + formatRupiah(total),
                "Info Pesanan", JOptionPane.INFORMATION_MESSAGE);
    }

    static void trackingPesanan() {

    	if (pesanan.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Anda belum melakukan Input Pesanan",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String resi = JOptionPane.showInputDialog(null,
                "Masukan nomor resi:", "Tracking Pesanan",
                JOptionPane.QUESTION_MESSAGE);

        if (resi == null) {
            konfirmasiKeluarAtauKembali();
            return;
        }

        resi = resi.trim().toUpperCase();
        for (int i = 0; i < pesanan.size(); i++) {
            ArrayList<String> data = pesanan.get(i);
            if (data.get(0).equals(resi)) {
                JOptionPane.showMessageDialog(null,
                        "Nomor Resi : " + data.get(0) + "\n"
                        + "Berat      : " + data.get(1) + "\n"
                        + "Jarak      : " + data.get(2) + "\n"
                        + "Total      : " + data.get(3) + "\n"
                        + "Status     : " + data.get(4),
                        "Status Pengiriman", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }

        
        JOptionPane.showMessageDialog(null, "Data tidak ditemukan",
                "Error", JOptionPane.ERROR_MESSAGE);
    }

    static Integer inputAngka(String pesan, String judul) {
        while (true) {
            String isian = JOptionPane.showInputDialog(null, pesan, judul,
                    JOptionPane.QUESTION_MESSAGE);

            if (isian == null) {
                if (konfirmasiKeluar()) {
                    System.exit(0);
                }
                return null;
            }

            try {
                int nilai = Integer.parseInt(isian.trim());
                if (nilai <= 0) {
                    JOptionPane.showMessageDialog(null, "Masukan angka lebih dari 0",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    return nilai;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Masukan angka",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    static boolean konfirmasiKeluar() {
        int konfirmasi = JOptionPane.showConfirmDialog(null,
                "Apakah anda ingin keluar ?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        return konfirmasi == 0;
    }

    static void konfirmasiKeluarAtauKembali() {
        if (konfirmasiKeluar()) {
            System.exit(0);
        }
    }

    static String formatRupiah(int angka) {
        String teks = String.format(Locale.US, "%,d", angka).replace(",", ".");
        return "Rp " + teks + ",-";
    }
}

