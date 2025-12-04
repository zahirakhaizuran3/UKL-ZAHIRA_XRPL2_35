/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklsoal2;

import java.util.Scanner;
public class UKLSOALX2 {

    public static void main(String[] args) {
        int[] pecahan = {100000, 50000, 20000, 10000, 5000, 2000, 1000};
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah uang (Rp): ");
        int jumlahUang = input.nextInt();
        
        if (jumlahUang > 10000000) {
            System.out.println("Uang anda terlalu banyak");
            return; 
        }
        
        int sisaUang = jumlahUang;
        
        System.out.println("Hasil Pecahan untuk Rp " + jumlahUang + ":");
        
        for (int nilaiPecahan : pecahan) {
            int jumlahLembar = sisaUang / nilaiPecahan;
            
            if (jumlahLembar > 0) {
                System.out.println(jumlahLembar + " Lembar Rp " + nilaiPecahan);
            }
            
            sisaUang %= nilaiPecahan;
            
            if (sisaUang == 0) {
                break;
            }
        }
        
        if (sisaUang > 0) {
            System.out.println("Sisa uang yang tidak bisa dipecah: Rp " + sisaUang);
        }
        
        input.close();
    }
}
