/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package s.percobaan1;

import javax.swing.JOptionPane;

/**
 *
 * @author Sirdzat
 */
public class SPercobaan1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int data[][] = {
            {4, 6, 4, 2, 8, 4, 2, 10},
            {4, 6, 4, 2, 8, 4, 2, 10}
        };

        
        System.out.println("first array:");
        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[0].length; b++) {
                System.out.print(data[a][b] + " ");
            }
            System.out.println();
        }

       
        int total = 0;
        int jumlahElemen = data.length * data[0].length;
        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[0].length; b++) {
                total += data[a][b];
            }
        }
        double rataRata = (double) total / jumlahElemen;
        System.out.println("\nNilai rata-rata array: " + rataRata);

        
        int cari = Integer.parseInt(JOptionPane.showInputDialog("Masukkan angka yang ingin dicari:"));
        boolean angkatemu = false;
        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[0].length; b++) {
                if (data[a][b] == cari) {
                    angkatemu = true;
                    int angkaBaru = Integer.parseInt(JOptionPane.showInputDialog("Masukkan angka baru untuk mengganti nilai " + cari ));
                    data[a][b] = angkaBaru;
                }
            }
        }

    if (angkatemu) {
            JOptionPane.showInternalMessageDialog(null,"angka ditemukan dalam array");
        }

        
        System.out.println("\nArray setelah perubahan:");
        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[0].length; b++) {
                System.out.print(data[a][b] + " ");
            }
            System.out.println();
        }

      
        int jumlahKolomGanjil = 0;
        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[0].length; b++) {
                if (b % 2 != 0) { 
                    jumlahKolomGanjil += data[a][b];
                }
            }
        }
        System.out.println("\nJumlah elemen pada indeks kolom ganjil: " + jumlahKolomGanjil);
    }
}
        
        
    
    
    
    