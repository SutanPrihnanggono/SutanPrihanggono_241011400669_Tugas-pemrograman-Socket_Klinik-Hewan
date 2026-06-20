/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class KlinikHewanClient {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            Socket socket = new Socket("localhost", 5000);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            System.out.println("====== KLINIK HEWAN SUTAN ======");

            System.out.print("Tanggal (dd-mm-yyyy) : ");
            String tanggal = input.nextLine();

            System.out.print("Nama Pemilik : ");
            String pemilik = input.nextLine();

            System.out.print("Nama Hewan : ");
            String hewan = input.nextLine();

            System.out.print("Jenis Hewan : ");
            String jenis = input.nextLine();

            System.out.println("\n=== DOKTER YANG BERTUGAS ===");
            System.out.println("1. Dr. Sutan");
            System.out.println("2. Dr. Andika");
            System.out.println("3. Dr. Vemas");

            System.out.print("Pilih Dokter (1/2/3 atau nama): ");
            String dokter = input.nextLine();

            System.out.println("\n=== DAFTAR LAYANAN ===");
            System.out.println("1. Konsultasi      - Rp50.000");
            System.out.println("2. Vaksin          - Rp150.000");
            System.out.println("3. Rawat Inap      - Rp300.000");
            System.out.println("4. Operasi         - Rp1.000.000");
            System.out.println("5. Grooming        - Rp80.000");
            System.out.println("6. Sterilisasi     - Rp700.000");
            System.out.println("7. USG             - Rp350.000");

            System.out.print(
                    "Pilih layanan (contoh: 1+2): ");
            String layanan = input.nextLine();
            layanan = layanan.replace("+", ",");

            System.out.println("\n=== DAFTAR PRODUK ===");
            System.out.println("1. Makanan Kucing  - Rp75.000 | Stok : 150");
            System.out.println("2. Makanan Anjing  - Rp95.000 | Stok : 120");
            System.out.println("3. Vitamin Hewan   - Rp45.000 | Stok : 200");
            System.out.println("4. Obat Cacing     - Rp35.000 | Stok : 180");
            System.out.println("5. Shampo Hewan    - Rp55.000 | Stok : 140");
            System.out.println("6. Obat Flu        - Rp40.000 | Stok : 170");
            System.out.println("7. Antibiotik      - Rp85.000 | Stok : 130");
            System.out.println("8. Obat Kutu       - Rp65.000 | Stok : 160");
            System.out.println("9. Susu Anak Kucing- Rp60.000 | Stok : 100");
            System.out.println("10. Pasir Kucing   - Rp50.000 | Stok : 250");
            System.out.println("11. Kalung Hewan   - Rp35.000 | Stok : 90");
            System.out.println("12. Mainan Hewan   - Rp25.000 | Stok : 110");
            System.out.println("13. Obat Telinga   - Rp70.000 | Stok : 80");
            System.out.println("14. Obat Mata      - Rp65.000 | Stok : 85");
            System.out.println("15. Pakan Burung   - Rp40.000 | Stok : 170");

            System.out.println("\nContoh :");
            System.out.println("1=2,3=1");
            System.out.println("Obat Flu=2,Antibiotik=1");

            System.out.print("Masukkan produk : ");
            String produk = input.nextLine();

            out.println(pemilik);
            out.println(hewan);
            out.println(jenis);
            out.println(dokter);
            out.println(tanggal);
            out.println(layanan);
            out.println(produk);

            String hasil;

            while ((hasil = in.readLine()) != null) {
                System.out.println(hasil);
            }

            in.close();
            out.close();
            socket.close();

        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}

