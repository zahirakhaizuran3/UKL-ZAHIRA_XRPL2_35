

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklsoal5;

/**
 *
 * @author HP
 */
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class UKLSOALX5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int skorKomputer = 0;
        int skorPemain = 0;
        ArrayList<Integer> riwayatKomputer = new ArrayList<>();
        ArrayList<Integer> riwayatPemain = new ArrayList<>();

        System.out.println("       Selamat Datang di Permainan Dadu    ");
        System.out.println("Tujuan: Mencapai 5 kemenangan pertama.");

        while (skorKomputer < 5 && skorPemain < 5) {
            
            int ronde = riwayatKomputer.size() + 1; 
            System.out.println("\n--- RONDE " + ronde + " ---");

            int daduKomputer = random.nextInt(6) + 1; 

            System.out.print("Tekan ENTER atau tombol apa saja untuk melempar dadu Anda...");
            input.nextLine(); 
            
            int daduPemain = random.nextInt(6) + 1; 

            System.out.println("Nilai Dadu Komputer: " + daduKomputer);
            System.out.println("Nilai Dadu Pemain:   " + daduPemain);

            String hasilRonde;
            if (daduPemain > daduKomputer) {
                skorPemain++;
                hasilRonde = "Pemain menang di ronde ini!";
            } else if (daduKomputer > daduPemain) {
                skorKomputer++;
                hasilRonde = "Komputer menang di ronde ini!";
            } else {
                hasilRonde = "Seri (Tidak ada penambahan skor).";
            }
            
            System.out.println("--> Hasil: " + hasilRonde);
            System.out.println("Skor Saat Ini: Pemain (" + skorPemain + ") vs Komputer (" + skorKomputer + ")");

            riwayatKomputer.add(daduKomputer);
            riwayatPemain.add(daduPemain);
        }

        // Pemenang Akhir
        String pemenangAkhir = (skorPemain > skorKomputer) ? "PEMAIN" : "KOMPUTER";
        System.out.println("Pemenangnya adalah: " + pemenangAkhir + "!");

        //Total Kemenangan
        System.out.println("\nTotal Kemenangan:");
        System.out.println("Pemain: " + skorPemain + " kali");
        System.out.println("Komputer: " + skorKomputer + " kali");
        
        //Riwayat Lemparan
       riwayat(riwayatKomputer, "Riwayat Komputer");
       riwayat(riwayatPemain, "Riwayat Pemain");

       
        input.close();
    }

   
    public static void riwayat(ArrayList<Integer> riwayat, String judul) {
        System.out.print("\n" + judul + ": [");
        for (int i = 0; i < riwayat.size(); i++) {
            System.out.print(riwayat.get(i));
            if (i < riwayat.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}