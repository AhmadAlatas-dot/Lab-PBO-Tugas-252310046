package com.ibik.pbo.Pembelajaran;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

// Soal 2: form penilaian
public class FormPenilaian extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JTextField txtNpm = new JTextField();
    private JTextField txtNama = new JTextField();
    private String[] huruf = { "A", "B", "C", "D", "E", "F" };
    private JRadioButton[] rbNilai = new JRadioButton[huruf.length];
    private ButtonGroup groupNilai = new ButtonGroup();

    private JButton btnSave = new JButton("Save");
    private JButton btnDelete = new JButton("Delete");
    private JButton btnClear = new JButton("Clear");

    private JMenuItem menuNew = new JMenuItem("New");
    private JMenuItem menuSave = new JMenuItem("Save");
    private JMenuItem menuExit = new JMenuItem("Exit");

    private String[][] data = {
            { "212310018", "FATHURAHMAN AL FARIDZI", "B" },
            { "212310019", "MUHAMMAD RAFI ZUHAIR ARTA", "C" },
            { "212310020", "MUHAMAD SUBHAN RIZKI AFIA", "A" } };
    private DefaultTableModel model = new DefaultTableModel(data,
            new String[] { "NPM", "Nama", "Nilai" });
    private JTable tabel = new JTable(model);

    FormPenilaian() {
        setTitle("Latihan 05");
        setSize(760, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(null);

        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu("File");
        file.add(menuNew);
        file.add(menuSave);
        file.add(menuExit);
        menuBar.add(file);
        menuBar.add(new JMenu("Edit"));
        menuBar.add(new JMenu("Help"));
        setJMenuBar(menuBar);

        JLabel judul = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
        judul.setFont(new Font("SansSerif", Font.BOLD, 18));
        tambah(judul, 0, 5, 745, 30);

        tambah(new JLabel("Data Mahasiswa"), 15, 40, 200, 20);
        tambah(new JLabel("NPM"), 15, 70, 100, 20);
        tambah(txtNpm, 15, 95, 300, 30);
        tambah(new JLabel("Nama"), 15, 135, 100, 20);
        tambah(txtNama, 15, 160, 300, 30);
        tambah(new JLabel("Nilai"), 15, 200, 100, 20);

        for (int i = 0; i < huruf.length; i++) {
            rbNilai[i] = new JRadioButton(huruf[i]);
            groupNilai.add(rbNilai[i]);
            tambah(rbNilai[i], 25 + (i * 48), 230, 45, 25);
        }

        tambah(btnSave, 15, 275, 95, 32);
        tambah(btnDelete, 118, 275, 95, 32);
        tambah(btnClear, 221, 275, 95, 32);
        tambah(new JScrollPane(tabel), 330, 45, 400, 300);

        btnSave.addActionListener(this);
        btnDelete.addActionListener(this);
        btnClear.addActionListener(this);
        menuNew.addActionListener(this);
        menuSave.addActionListener(this);
        menuExit.addActionListener(this);
        setVisible(true);
    }

    private void tambah(JComponent komponen, int x, int y, int lebar, int tinggi) {
        komponen.setBounds(x, y, lebar, tinggi);
        add(komponen);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object sumber = e.getSource();

        if (sumber == btnSave || sumber == menuSave) {
            simpan();
        } else if (sumber == btnDelete) {
            int baris = tabel.getSelectedRow();
            if (baris >= 0) {
                model.removeRow(baris);
            } else {
                JOptionPane.showMessageDialog(this, "Pilih data di tabel dulu");
            }
        } else if (sumber == btnClear || sumber == menuNew) {
            bersihkan();
        } else if (sumber == menuExit) {
            System.exit(0);
        }
    }

    private void simpan() {
        String nilai = "";
        for (int i = 0; i < huruf.length; i++) {
            if (rbNilai[i].isSelected()) {
                nilai = huruf[i];
            }
        }

        if (txtNpm.getText().isEmpty() || txtNama.getText().isEmpty() || nilai.isEmpty()) {
            JOptionPane.showMessageDialog(this, "NPM, Nama, dan Nilai harus diisi");
            return;
        }

        model.addRow(new String[] { txtNpm.getText(), txtNama.getText(), nilai });
        bersihkan();
    }

    private void bersihkan() {
        txtNpm.setText("");
        txtNama.setText("");
        groupNilai.clearSelection();
    }
}
