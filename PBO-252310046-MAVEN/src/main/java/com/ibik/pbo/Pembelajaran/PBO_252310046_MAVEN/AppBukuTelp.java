package com.ibik.pbo.Pembelajaran.PBO_252310046_MAVEN;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AppBukuTelp {

    static ArrayList<ArrayList<String>> bukuTelp = new ArrayList<ArrayList<String>>();

    
    static ArrayList<String> field = new ArrayList<String>();

    public static void main(String[] args) {
        field.add("Nama Lengkap");
        field.add("Alamat");
        field.add("No Telp");

        isiDataAwal();

        boolean jalan = true;
        while (jalan) {
            String menu = JOptionPane.showInputDialog(null,
                    "=== BUKU TELEPON ===\n"
                    + "1. Lihat Data\n"
                    + "2. Tambah Data\n"
                    + "3. Keluar\n\n"
                    + "Masukan pilihan menu:",
                    "Menu Buku Telepon", JOptionPane.QUESTION_MESSAGE);

            if (menu == null) {
                int konfirmasi = JOptionPane.showConfirmDialog(null,
                        "Apakah anda ingin keluar ?", "Konfirmasi",
                        JOptionPane.YES_NO_OPTION);
                if (konfirmasi == 0) {
                    jalan = false;
                }
            } else if (menu.equals("1")) {
                lihatData();
            } else if (menu.equals("2")) {
                tambahData();
            } else if (menu.equals("3")) {
                jalan = false;
            } else {
                JOptionPane.showMessageDialog(null, "Menu yang anda masukan salah",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        JOptionPane.showMessageDialog(null, "Terimakasih");
    }

    static void isiDataAwal() {
        ArrayList<String> k1 = new ArrayList<String>();
        k1.add("Septian Cahyadi");
        k1.add("Dramaga cantik residance II, Bogor");
        k1.add("+62 899-9506-210");
        bukuTelp.add(k1);

        ArrayList<String> k2 = new ArrayList<String>();
        k2.add("Isnan Mulia");
        k2.add("Jl.Manunggal, Bogor");
        k2.add("+62 819-3208-0875");
        bukuTelp.add(k2);

        ArrayList<String> k3 = new ArrayList<String>();
        k3.add("Edi Nurachmand");
        k3.add("Taman Cimanggu Permai, Bogor");
        k3.add("+62 856-9380-0384");
        bukuTelp.add(k3);
    }

    static void lihatData() {
        String hasil = "";
        for (int i = 0; i < bukuTelp.size(); i++) {
            hasil += "Data ke-" + (i + 1) + "\n";
            for (int j = 0; j < field.size(); j++) {
                hasil += field.get(j) + " : " + bukuTelp.get(i).get(j) + "\n";
            }
            hasil += "\n";
        }
        JOptionPane.showMessageDialog(null, hasil, "Daftar Buku Telepon",
                JOptionPane.INFORMATION_MESSAGE);
    }

    static void tambahData() {
        ArrayList<String> kontakBaru = new ArrayList<String>();

        for (int i = 0; i < field.size(); i++) {
            String isian = JOptionPane.showInputDialog(null,
                    "Masukan " + field.get(i) + ":",
                    "Data array ke-" + i, JOptionPane.QUESTION_MESSAGE);

            if (isian == null) {
                JOptionPane.showMessageDialog(null, "Tambah data dibatalkan",
                        "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            if (isian.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Field " + field.get(i) + " tidak boleh kosong",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            kontakBaru.add(isian.trim());
        }

        bukuTelp.add(kontakBaru);
        JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan",
                "Info", JOptionPane.INFORMATION_MESSAGE);
    }
}
