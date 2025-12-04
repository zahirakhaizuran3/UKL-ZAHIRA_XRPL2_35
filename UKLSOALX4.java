/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklsoal4;

/**
 *
 * @author HP
 */
import java.util.HashSet;
import java.util.Set;

public class UKLSOALX4{

    public static int duplikat1(int[] arr) {
      
        Set<Integer> setUnik = new HashSet<>();
        
        for (int elemen : arr) {
           
            if (!setUnik.add(elemen)) {
         
                return elemen;
            }
        }
      
        return -1;
    }

    public static void main(String[] args) {
        int[] dataArray = {1, 2, 3, 4, 2, 5};
        
        System.out.println("Array yang diperiksa: {1, 2, 3, 4, 2, 5}");
        
        int duplikat = duplikat1(dataArray);
        
        if (duplikat != -1) {
            System.out.println("Array memiliki elemen duplikat: " + duplikat);
        } else { 
            System.out.println("Array tidak memiliki elemen duplikat.");
        }
    }
}