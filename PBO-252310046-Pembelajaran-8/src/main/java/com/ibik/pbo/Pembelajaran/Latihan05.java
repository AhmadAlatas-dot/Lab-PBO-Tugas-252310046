package com.ibik.pbo.Pembelajaran;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class Latihan05 extends JFrame implements KeyListener {

    private static final long serialVersionUID = 1L;

    private final int lebar = 500;
    private final int tinggi = 300;
    private final int ukuran = 60;
    private final int langkah = 20;

    // gambar roket menghadap kanan, bawah, kiri, atas
    private ImageIcon kanan = buatRoket(0);
    private ImageIcon bawah = buatRoket(1);
    private ImageIcon kiri = buatRoket(2);
    private ImageIcon atas = buatRoket(3);

    private JLabel roket = new JLabel(kanan);
    private int x = 220;
    private int y = 120;

    Latihan05() {
        setTitle("Contoh Key Listener");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel layar = new JPanel(null);
        layar.setBackground(Color.BLUE);
        layar.setPreferredSize(new Dimension(lebar, tinggi));
        roket.setBounds(x, y, ukuran, ukuran);
        layar.add(roket);
        setContentPane(layar);

        addKeyListener(this);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Latihan05();
    }

    private ImageIcon buatRoket(int putar) {
        BufferedImage img = new BufferedImage(ukuran, ukuran, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.rotate(Math.toRadians(90 * putar), ukuran / 2.0, ukuran / 2.0);
        g.setColor(Color.ORANGE); // api
        g.fillPolygon(new int[] { 2, 16, 16 }, new int[] { 30, 22, 38 }, 3);
        g.setColor(Color.DARK_GRAY); // sayap
        g.fillPolygon(new int[] { 14, 28, 28 }, new int[] { 10, 22, 38 }, 3);
        g.fillPolygon(new int[] { 14, 28, 28 }, new int[] { 50, 38, 22 }, 3);
        g.setColor(Color.WHITE); // badan
        g.fillOval(16, 18, 42, 24);
        g.setColor(Color.BLACK); // jendela
        g.fillOval(34, 25, 10, 10);
        g.dispose();
        return new ImageIcon(img);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int kode = e.getKeyCode();

        if (kode == KeyEvent.VK_A || kode == KeyEvent.VK_LEFT) {
            x = x - langkah;
        } else if (kode == KeyEvent.VK_D || kode == KeyEvent.VK_RIGHT) {
            x = x + langkah;
        } else if (kode == KeyEvent.VK_W || kode == KeyEvent.VK_UP) {
            y = y - langkah;
        } else if (kode == KeyEvent.VK_S || kode == KeyEvent.VK_DOWN) {
            y = y + langkah;
        } else {
            return;
        }

        // jika sampai di ujung, ganti gambar
        if (x <= 0) {
            x = 0;
            roket.setIcon(kanan);
        } else if (x >= lebar - ukuran) {
            x = lebar - ukuran;
            roket.setIcon(kiri);
        }
        if (y <= 0) {
            y = 0;
            roket.setIcon(bawah);
        } else if (y >= tinggi - ukuran) {
            y = tinggi - ukuran;
            roket.setIcon(atas);
        }

        roket.setLocation(x, y);
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}
}
