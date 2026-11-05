package Latihan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import javax.swing.JOptionPane;

public class Latihan04 {

	    public static void main(String[] args) {
	        String[][] contoh = {
	            {"Septian Cahyadi", "Dramaga cantik residance II, Bogor", "+62 899-9506-210"},
	            {"Isnan Mulia", "Jl.Manunggal, Bogor", "+62 819-3208-0875"},
	            {"Edi Nurachmand", "Taman Cimanggu Permai, Bogor", "+62 856-9380-0384"}
	        };
	        String[] kolom = {"Nama Lengkap", "Alamat", "No Telp"};

	        ArrayList<ArrayList<String>> data = new ArrayList<ArrayList<String>>();
	        for (int i = 0; i < contoh.length; i++) {
	            data.add(new ArrayList<String>());
	            for (int j = 0; j < kolom.length; j++) {
	                String s = JOptionPane.showInputDialog(
	                        "Data ke-" + (i + 1) + " - " + kolom[j], contoh[i][j]);
	                data.get(i).add(s);
	            }
	        }

	        Collections.sort(data, new Comparator<ArrayList<String>>() {
	            @Override
	            public int compare(ArrayList<String> a, ArrayList<String> b) {
	                return a.get(0).compareToIgnoreCase(b.get(0));
	            }
	        });

	        StringBuilder sb = new StringBuilder();
	        sb.append(String.format("%-20s %-38s %s%n", kolom[0], kolom[1], kolom[2]));
	        for (ArrayList<String> baris : data) {
	            sb.append(String.format("%-20s %-38s %s%n", baris.get(0), baris.get(1), baris.get(2)));
	        }
	        JOptionPane.showMessageDialog(null, sb.toString(),
	                "Data (Ascending berdasarkan Nama Lengkap)", JOptionPane.INFORMATION_MESSAGE);
	        }
}
