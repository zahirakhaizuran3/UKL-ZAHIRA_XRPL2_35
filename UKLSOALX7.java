/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklsoal7;

/**
 *
 * @author HP
 */
import java.util.Scanner;

public class UKLSOALX7 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah jenis cookies yang ingin dihitung: ");
        int jumlahJenis = input.nextInt();
        input.nextLine(); // membersihkan enter

        int totalLabaRugi = 0;

        System.out.println("\n===== ANALISIS LABA / RUGI JOYO COOKIES BAKERY =====\n");

        for (int i = 1; i <= jumlahJenis; i++) {

            System.out.println("Data Cookies ke-" + i);

            // Input nama cookies
            System.out.print("Nama Cookies: ");
            String nama = input.nextLine();

            // Input harga
            System.out.print("Harga produksi per bungkus: ");
            int hargaProduksi = input.nextInt();

            System.out.print("Harga jual per bungkus: ");
            int hargaJual = input.nextInt();

            // Input jumlah terjual
            System.out.print("Jumlah bungkus terjual: ");
            int jumlahTerjual = input.nextInt();
            input.nextLine(); // bersihkan enter

            // Hitung laba/rugi
            int labaRugi = (hargaJual - hargaProduksi) * jumlahTerjual;
            totalLabaRugi += labaRugi;

            // Tampilkan hasil per jenis cookies
            System.out.println(">> Hasil Analisis: ");
            if (labaRugi > 0) {
                System.out.println("   Laba untuk " + nama + ": Rp " + labaRugi);
            } else if (labaRugi < 0) {
                System.out.println("   Rugi untuk " + nama + ": Rp " + labaRugi);
            } else {
                System.out.println("   Impas (Tidak Laba, Tidak Rugi)");
            }

            System.out.println("-------------------------------------\n");
        }

        // Tampilkan total keseluruhan
        System.out.println("===== TOTAL LABA / RUGI TOKO =====");
        if (totalLabaRugi > 0) {
            System.out.println("Total Laba Toko: Rp " + totalLabaRugi);
        } else if (totalLabaRugi < 0) {
            System.out.println("Total Rugi Toko: Rp " + totalLabaRugi);
        } else {
            System.out.println("Toko dalam keadaan impas.");
        }
    }
}
