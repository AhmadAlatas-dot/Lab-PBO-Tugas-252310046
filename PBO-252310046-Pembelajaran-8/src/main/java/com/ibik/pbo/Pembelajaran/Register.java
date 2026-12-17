package com.ibik.pbo.Pembelajaran;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

// Soal 2: halaman Register
public class Register extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JTextField txtNama = new JTextField();
    private JTextField txtEmail = new JTextField();
    private JTextField txtPhone = new JTextField();
    private JRadioButton rbFemale = new JRadioButton("Female");
    private JRadioButton rbMale = new JRadioButton("Male");
    private JComboBox<String> cbNegara = new JComboBox<>(
            new String[] { "Indonesia", "India", "Aus", "U.S.A", "England", "Newzealand" });
    private JButton btnSubmit = new JButton("Submit");

    Register() {
        setTitle("Register");
        setSize(340, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(null);

        tambah(new JLabel("Fullname"), 20, 20, 80, 28);
        tambah(txtNama, 110, 20, 190, 28);
        tambah(new JLabel("Email"), 20, 60, 80, 28);
        tambah(txtEmail, 110, 60, 190, 28);
        tambah(new JLabel("Phone"), 20, 100, 80, 28);
        tambah(txtPhone, 110, 100, 190, 28);
        tambah(new JLabel("Gender"), 20, 140, 80, 28);
        tambah(rbFemale, 110, 140, 90, 28);
        tambah(rbMale, 205, 140, 90, 28);
        tambah(new JLabel("Citizenship"), 20, 180, 80, 28);
        tambah(cbNegara, 110, 180, 190, 28);
        tambah(btnSubmit, 110, 225, 190, 32);
        tambah(new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER), 0, 270, 325, 20);

        ButtonGroup group = new ButtonGroup();
        group.add(rbFemale);
        group.add(rbMale);

        btnSubmit.addActionListener(this);
        setVisible(true);
    }

    private void tambah(JComponent komponen, int x, int y, int lebar, int tinggi) {
        komponen.setBounds(x, y, lebar, tinggi);
        add(komponen);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (txtNama.getText().isEmpty() || txtEmail.getText().isEmpty()
                || txtPhone.getText().isEmpty()
                || (!rbFemale.isSelected() && !rbMale.isSelected())) {
            JOptionPane.showMessageDialog(this, "Semua data harus diisi");
            return;
        }

        String gender = rbMale.isSelected() ? "Male" : "Female";
        String data = "Data anda adalah:"
                + "\nFullname: " + txtNama.getText()
                + "\nEmail: " + txtEmail.getText()
                + "\nPhone: " + txtPhone.getText()
                + "\nGender: " + gender
                + "\nCitizenship: " + cbNegara.getSelectedItem();

        JOptionPane.showMessageDialog(this, data, "Berhasil ditambahkan",
                JOptionPane.PLAIN_MESSAGE);
        new Latihan02(); // kembali ke Login
        dispose();
    }
}
