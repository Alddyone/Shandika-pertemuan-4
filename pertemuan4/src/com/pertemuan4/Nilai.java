package com.pertemuan4;

import java.util.Scanner;

public class Nilai {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> daftarbelanja = new ArrayList<String>();

        while (true) {
            System.out.println("Masukkan nama barang: ");
            String barang = scanner.nextLine();
            if (barang.equalsIgnoreCase("END")) {
                break;
            }
            daftarbelanja.add(barang);
        }
        System.out.println("Daftar Belanja: " + daftarbelanja);
        for (String item : daftarbelanja) {
            System.out.println("- " + item);
        }
            
        scanner.close();
    }    
}