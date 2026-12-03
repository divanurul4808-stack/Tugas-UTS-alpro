package Documents;

import java.util.Scanner;

public class MenghitungUmur {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String nama;
        int tahunLahir, tahunSekarang, umur;

        System.out.print("Masukkan nama: ");
        nama = input.nextLine();

        System.out.print("Masukkan tahun lahir: ");
        tahunLahir = input.nextInt();

        System.out.print("Masukkan tahun sekarang: ");
        tahunSekarang = input.nextInt();

        umur = tahunSekarang - tahunLahir;

        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur + " tahun");

        input.close();
    }
}