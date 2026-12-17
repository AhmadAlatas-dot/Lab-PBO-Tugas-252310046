package com.ibik.pbo.Pembelajaran;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Latihan02 extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JTextField txtEmail = new JTextField();
    private JPasswordField txtPassword = new JPasswordField();
    private JButton btnRegister = new JButton("Register");
    private JButton btnLogin = new JButton("Login");

    Latihan02() {
        setTitle("Login");
        setSize(340, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(null);

        tambah(new JLabel("Email"), 20, 20, 80, 28);
        tambah(txtEmail, 100, 20, 200, 28);
        tambah(new JLabel("Password"), 20, 60, 80, 28);
        tambah(txtPassword, 100, 60, 200, 28);
        tambah(new JCheckBox("Remember password ?"), 100, 95, 200, 25);
        tambah(btnRegister, 100, 130, 95, 30);
        tambah(btnLogin, 205, 130, 95, 30);
        tambah(new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER), 0, 180, 325, 20);

        btnRegister.addActionListener(this);
        btnLogin.addActionListener(this);
        setVisible(true);
    }

    private void tambah(JComponent komponen, int x, int y, int lebar, int tinggi) {
        komponen.setBounds(x, y, lebar, tinggi);
        add(komponen);
    }

    public static void main(String[] args) {
        new Latihan02();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegister) {
            new Register();
            dispose();
        } else if (e.getSource() == btnLogin) {
            String email = txtEmail.getText();
            String password = new String(txtPassword.getPassword());

            if (email.equals("asdos.pbo@ibik.ac.id") && password.equals("123456")) {
                JOptionPane.showMessageDialog(this, "Selamat datang Asisten Dosen PBO",
                        "Data ditemukan", JOptionPane.PLAIN_MESSAGE);
                new FormPenilaian();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Email atau password salah",
                        "Gagal", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
