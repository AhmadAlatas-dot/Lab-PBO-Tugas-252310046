package Latihan;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class LAtihan02 {

    static ArrayList<ArrayList<Integer>> inputMatrix(String nama, int[][] contoh) {
        ArrayList<ArrayList<Integer>> m = new ArrayList<ArrayList<Integer>>();
        for (int i = 0; i < 2; i++) {
            m.add(new ArrayList<Integer>());
            for (int j = 0; j < 2; j++) {
                String s = JOptionPane.showInputDialog(
                        "Matrix " + nama + "[" + i + "][" + j + "] (contoh: " + contoh[i][j] + ")");
                m.get(i).add(Integer.parseInt(s.trim()));
            }
        }
        return m;
    }

    static String tampil(String nama, ArrayList<ArrayList<Integer>> m) {
        StringBuilder sb = new StringBuilder("Matrix " + nama + ":\n");
        for (ArrayList<Integer> baris : m) {
            for (int v : baris) sb.append(v).append("\t");
            sb.append("\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> A = inputMatrix("A", new int[][]{{1, 3}, {9, 5}});
        ArrayList<ArrayList<Integer>> B = inputMatrix("B", new int[][]{{4, 5}, {3, 6}});

        // C = A * B  ->  C[i][j] = jumlah dari A[i][k] * B[k][j]
        ArrayList<ArrayList<Integer>> C = new ArrayList<ArrayList<Integer>>();
        for (int i = 0; i < 2; i++) {
            C.add(new ArrayList<Integer>());
            for (int j = 0; j < 2; j++) {
                int hasil = 0;
                for (int k = 0; k < 2; k++) {
                    hasil += A.get(i).get(k) * B.get(k).get(j);
                }
                C.get(i).add(hasil);
            }
        }

        JOptionPane.showMessageDialog(null,
                tampil("A", A) + "\n" + tampil("B", B) + "\n" + tampil("C = A * B", C),
                "Hasil Perhitungan", JOptionPane.INFORMATION_MESSAGE);
    }
}