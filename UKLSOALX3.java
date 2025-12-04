/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklsoal3;

/**
 *
 * @author HP
 */
import java.util.Scanner;
import java.util.Random;

public class UKLSOALX3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        String jawabanLanjut = "ya";
        
        System.out.println("         Selamat Datang di Kuis Otak!      ");
        
        while (jawabanLanjut.equalsIgnoreCase("ya")) {
            
            
            int bil1 = random.nextInt(10) + 1; 
            int bil2 = random.nextInt(10) + 1; 
            
            int operatorIndex = random.nextInt(3); 
            char operator;
            double hasilBenar;
            
            switch (operatorIndex) {
                case 0: 
                    operator = '*';
                    hasilBenar = bil1 * bil2;
                    break;
                    
                case 1: 
                    operator = '/';
                    int hasilBulat = random.nextInt(10) + 1; 
                    bil1 = bil2 * hasilBulat; 
                    hasilBenar = hasilBulat;
                    break;
                  
                case 2: 
                    operator = '%';
                    
                    if (bil1 < bil2) {
                        int temp = bil1;
                        bil1 = bil2;
                        bil2 = temp;
                    }
                    hasilBenar = bil1 % bil2;
                    break;
                default:
                    continue; 
            }
            
            System.out.println("\n-------------------------------------------");
            System.out.printf("Berapa hasil dari %d %c %d = ?\n", bil1, operator, bil2);
            System.out.print("Jawaban Anda: ");
            
            double jawabanUser = input.nextDouble(); 
            
            if (Math.abs(jawabanUser - hasilBenar) < 0.0001) { 
                System.out.println(" Jawaban TEPAT! " + bil1 + " " + operator + " " + bil2 + " = " + String.format("%.0f", hasilBenar));
            } else {
                System.out.println(" Jawaban SALAH.");
                System.out.println("Jawaban yang benar adalah: " + String.format("%.0f", hasilBenar));
            }
            
            System.out.println("-------------------------------------------");
            System.out.print("Lanjutkan kuis? (ya/tidak): ");
            jawabanLanjut = input.next(); 
        }
       
        input.close();
    }
}