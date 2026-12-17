package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;

public class Latihan04 extends JFrame implements MouseListener {

    private static final long serialVersionUID = 1L;

    private JButton[] kotak = new JButton[9];
    private JLabel lblScore = new JLabel("Score X:0  O:0", SwingConstants.CENTER);
    private String giliran = "X";
    private int scoreX = 0;
    private int scoreO = 0;


    private int[][] garis = {
            { 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 },
            { 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 },
            { 0, 4, 8 }, { 2, 4, 6 } };

    Latihan04() {
        setTitle("Tic Tac Toe");
        setSize(300, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel papan = new JPanel(new GridLayout(3, 3));
        for (int i = 0; i < 9; i++) {
            kotak[i] = new JButton("");
            kotak[i].addMouseListener(this);
            papan.add(kotak[i]);
        }

        add(lblScore, BorderLayout.NORTH);
        add(papan, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Latihan04();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        JButton tombol = (JButton) e.getSource();
        if (!tombol.getText().isEmpty()) {
            return; // kotak sudah terisi
        }
        tombol.setText(giliran);

        if (menang()) {
            if (giliran.equals("X")) {
                scoreX++;
            } else {
                scoreO++;
            }
            lblScore.setText("Score X:" + scoreX + "  O:" + scoreO);
            int poin = giliran.equals("X") ? scoreX : scoreO;
            JOptionPane.showMessageDialog(this, giliran + " got point " + poin);
            ulang();
        } else if (penuh()) {
            JOptionPane.showMessageDialog(this, "Seri");
            ulang();
        } else {
            giliran = giliran.equals("X") ? "O" : "X";
        }
    }

    private boolean menang() {
        for (int[] g : garis) {
            if (kotak[g[0]].getText().equals(giliran)
                    && kotak[g[1]].getText().equals(giliran)
                    && kotak[g[2]].getText().equals(giliran)) {
                return true;
            }
        }
        return false;
    }

    private boolean penuh() {
        for (JButton k : kotak) {
            if (k.getText().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private void ulang() {
        for (JButton k : kotak) {
            k.setText("");
        }
        giliran = "X";
    }

    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}
}
