/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uklsoal6;

/**
 *
 * @author HP
 */
import java.util.Scanner;

public class UKLSOALX6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // input data
        System.out.print("Nama Peminjam: ");
        String nama = input.nextLine();

        System.out.print("Judul Buku: ");
        String judul = input.nextLine();

        System.out.print("Kategori Buku (Novel/Cerpen/Ilmiah) : ");
        String kategori = input.next().toLowerCase();

        System.out.print("Lama Peminjaman (hari): ");
        int lama = input.nextInt();

        int tarif = 0;

        // tarif per-kategori
        switch (kategori) {
            case "novel":
                tarif = 2000;
                break;
            case "cerpen":
                tarif = 1500;
                break;
            case "ilmiah":
                tarif = 1000;
                break;
            default:
                System.out.println("Kategori tidak valid!");
                return;
        }

        // hitung biaya
        int biayaAwal = tarif * lama;
        int denda = 0;

        if (lama > 7) {
            int hariTerlambat = lama - 7;
            denda = hariTerlambat * 500;
        }

        int totalAkhir = biayaAwal + denda;

        
        System.out.println("\n===== DETAIL PEMINJAMAN =====");
        System.out.println("Nama Peminjam       : " + nama);
        System.out.println("Judul Buku          : " + judul);
        System.out.println("Kategori Buku       : " + kategori);
        System.out.println("Lama Peminjaman     : " + lama + " hari");
        System.out.println("Biaya Peminjaman    : Rp " + biayaAwal);
        System.out.println("Denda Keterlambatan : Rp " + denda);
        System.out.println("Total Biaya Akhir   : Rp " + totalAkhir);
    }}



     