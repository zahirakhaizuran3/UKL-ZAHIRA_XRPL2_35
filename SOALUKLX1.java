/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.soaluklx;

import java.util.Scanner;

public class SOALUKLX1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan (100 - 1000): ");
        int angka = input.nextInt();

        // Validasi rentang input
        if (angka < 100 || angka > 1000) {
            System.out.println("Angka harus berada dalam rentang 100 sampai 1000.");
            return;
        }

        boolean prima = true;

        for (int i = 2; i <= Math.sqrt(angka); i++) {
            if (angka % i == 0) {
                prima = false;
                break;
            }
        }

        if (prima) {
            System.out.println(angka + " adalah bilangan prima");
        } else {
            System.out.println(angka + " bukan bilangan prima");
        }
    }
}
