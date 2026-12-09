package Quiz2;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

public class Batu_Gunting_Kertas extends JFrame implements ActionListener {

    // ===Komponen yang dipakai===
    JButton btnBatu, btnGunting, btnKertas;
    JLabel lblJudul, lblKamu, lblKomputer, lblHasil, lblSkor;

    // ===Variabel skor===
    int skorKamu = 0;
    int skorKomputer = 0;

    // ===Constructor====
    Batu_Gunting_Kertas() {
        // Pengaturan jendela
        setTitle("Batu Gunting Kertas");
        setSize(400, 350);
        setLayout(null); 
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // Label judul
        lblJudul = new JLabel("BATU GUNTING KERTAS", SwingConstants.CENTER);
        lblJudul.setBounds(50, 20, 300, 30);
        add(lblJudul);

        // Tiga tombol pilihan: setBounds(x, y, lebar, tinggi)
        btnBatu = new JButton("Batu");
        btnBatu.setBounds(20, 70, 100, 40);
        add(btnBatu);

        btnGunting = new JButton("Gunting");
        btnGunting.setBounds(140, 70, 100, 40);
        add(btnGunting);

        btnKertas = new JButton("Kertas");
        btnKertas.setBounds(260, 70, 100, 40);
        add(btnKertas);

        // Label untuk menampilkan pilihan kamu
        lblKamu = new JLabel("Pilihan kamu: -", SwingConstants.CENTER);
        lblKamu.setBounds(50, 130, 300, 25);
        add(lblKamu);

        // Label untuk menampilkan pilihan komputer
        lblKomputer = new JLabel("Pilihan komputer: -", SwingConstants.CENTER);
        lblKomputer.setBounds(50, 160, 300, 25);
        add(lblKomputer);

        // Label hasil (menang / kalah / seri)
        lblHasil = new JLabel("Silakan pilih!", SwingConstants.CENTER);
        lblHasil.setBounds(50, 200, 300, 30);
        add(lblHasil);

        // Label skor
        lblSkor = new JLabel("Skor Kamu: 0  |  Skor Komputer: 0", SwingConstants.CENTER);
        lblSkor.setBounds(50, 250, 300, 25);
        add(lblSkor);

        // Daftarkan ActionListener ke tiap tombol
        btnBatu.addActionListener(this);
        btnGunting.addActionListener(this);
        btnKertas.addActionListener(this);

        // Tampilkan jendela (taruh paling akhir)
        setVisible(true);
    }

    // ===Method ini otomatis dipanggil saat tombol dikli===
    @Override
    public void actionPerformed(ActionEvent e) {

        // 1. Cari tahu tombol mana yang diklik
        String pilihanKamu = "";
        if (e.getSource() == btnBatu) {
            pilihanKamu = "Batu";
        } else if (e.getSource() == btnGunting) {
            pilihanKamu = "Gunting";
        } else if (e.getSource() == btnKertas) {
            pilihanKamu = "Kertas";
        }

        // 2. Komputer memilih secara acak pakai Math.random()
        int angka = (int) (Math.random() * 3);
        String pilihanKomputer = "";
        if (angka == 0) {
            pilihanKomputer = "Batu";
        } else if (angka == 1) {
            pilihanKomputer = "Gunting";
        } else {
            pilihanKomputer = "Kertas";
        }

        // 3. Tampilkan pilihan masing-masing
        lblKamu.setText("Pilihan kamu: " + pilihanKamu);
        lblKomputer.setText("Pilihan komputer: " + pilihanKomputer);

        // 4. Tentukan pemenang
        String hasil = "";
        if (pilihanKamu.equals(pilihanKomputer)) {
            hasil = "SERI!";
        } else if (pilihanKamu.equals("Batu") && pilihanKomputer.equals("Gunting")) {
            hasil = "KAMU MENANG!";
            skorKamu++;
        } else if (pilihanKamu.equals("Gunting") && pilihanKomputer.equals("Kertas")) {
            hasil = "KAMU MENANG!";
            skorKamu++;
        } else if (pilihanKamu.equals("Kertas") && pilihanKomputer.equals("Batu")) {
            hasil = "KAMU MENANG!";
            skorKamu++;
        } else {
            hasil = "KOMPUTER MENANG!";
            skorKomputer++;
        }

        // 5. Tampilkan hasil dan skor
        lblHasil.setText(hasil);
        lblSkor.setText("Skor Kamu: " + skorKamu + "  |  Skor Komputer: " + skorKomputer);

        // 6. Tampilkan kotak dialog
        JOptionPane.showMessageDialog(null, hasil);
    }

    // ===Method main===
    public static void main(String[] args) {
        new Batu_Gunting_Kertas();
    }
}
