package com.pertemuan4;

import java.util.Scanner;

public class Kasir{
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);  
        System.out.println("Masukkan nama pembeli: ");
        String nama = scanner.nextLine();
        System.out.println("Nama: " + nama);

        System.out.println("Masukkan nama barang: ");
        String barang = scanner.nextLine();
        System.out.println("barang: " + barang);

        System.out.println("Harga barang: ");
        String harga = scanner.nextLine();
        System.out.println("harga: " + harga);

        System.out.println("Jumlah Barang: ");
        int jumlah = scanner.nextInt();
        System.out.println("jumlah: " + jumlah);
        float total = Float.parseFloat(harga) * jumlah;
        System.out.println("Total harga: " + total);

        System.out.println("Nama: " + nama);
        System.out.println("barang: " + barang);
        System.out.println("harga: " + harga);
        System.out.println("jumlah: " + jumlah);
        System.out.println("Total harga: " + total);
    
    }
}
