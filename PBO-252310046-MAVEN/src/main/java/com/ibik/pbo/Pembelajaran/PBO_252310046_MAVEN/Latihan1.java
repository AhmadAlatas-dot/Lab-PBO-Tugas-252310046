package com.ibik.pbo.Pembelajaran.PBO_252310046_MAVEN;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;

public class Latihan1 extends JFrame {

	 private static final long serialVersionUID = 1L;
	    
    Latihan1() {
        setTitle("Latihan 1");
        setSize(320, 140);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        GenerateUI(this);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Latihan1();
    }

    private void GenerateUI(Latihan1 frame) {
        //kode unicode dipakai agar huruf Jepang dan Thailand tidak rusak di Eclipse
        final String halo = "\u30CF\u30ED\u30FC";
        final String semua = "\u0E17\u0E38\u0E01\u0E04\u0E19";

        JButton button1 = new JButton(halo);
        JButton button2 = new JButton(semua);
        JButton button3 = new JButton("IBIK");

        //posisi X, Y, lebar, tinggi
        button1.setBounds(55, 15, 90, 30);
        button2.setBounds(160, 15, 90, 30);
        button3.setBounds(108, 58, 90, 30);

        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,
                        halo + " is a word for 'Hello'",
                        "You just click " + halo,
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,
                        semua + " is a word for 'Everyone'",
                        "You just click " + semua,
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,
                        "IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'",
                        "You just click IBIK",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        frame.add(button1);
        frame.add(button2);
        frame.add(button3);
        frame.setLayout(null);
    }
}
