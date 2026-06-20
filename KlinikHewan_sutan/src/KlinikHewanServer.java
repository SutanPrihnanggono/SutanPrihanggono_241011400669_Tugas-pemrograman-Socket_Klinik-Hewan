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

public class KlinikHewanServer {

    public static void main(String[] args) {

        try {

            ServerSocket server = new ServerSocket(5000);

            System.out.println("=============================");
            System.out.println("SERVER KLINIK HEWAN AKTIF");
            System.out.println("Menunggu client...");
            System.out.println("=============================");

            Socket socket = server.accept();

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            String pemilik = in.readLine();
            String hewan = in.readLine();
            String jenis = in.readLine();
            String dokter = in.readLine();
            String tanggal = in.readLine();
            String layanan = in.readLine();
            String produk = in.readLine();

            // DOKTER
            String namaDokter = "";

            switch (dokter.toLowerCase()) {

                case "1":
                case "sutan":
                case "dr. sutan":
                    namaDokter = "Dr. Sutan";
                    break;

                case "2":
                case "andika":
                case "dr. andika":
                    namaDokter = "Dr. Andika";
                    break;

                case "3":
                case "vemas":
                case "dr. vemas":
                    namaDokter = "Dr. Vemas";
                    break;

                default:
                    namaDokter = dokter;
            }

            // LAYANAN
            String detailLayanan = "";
            int totalLayanan = 0;

            String[] daftarLayanan = layanan.split(",");

            for (String l : daftarLayanan) {

                l = l.trim().toLowerCase();

                String nama = "";
                int biaya = 0;

                switch (l) {

                    case "1":
                    case "konsultasi":
                        nama = "Konsultasi";
                        biaya = 50000;
                        break;

                    case "2":
                    case "vaksin":
                        nama = "Vaksin";
                        biaya = 150000;
                        break;

                    case "3":
                    case "rawat inap":
                        nama = "Rawat Inap";
                        biaya = 300000;
                        break;

                    case "4":
                    case "operasi":
                        nama = "Operasi";
                        biaya = 1000000;
                        break;

                    case "5":
                    case "grooming":
                        nama = "Grooming";
                        biaya = 80000;
                        break;

                    case "6":
                    case "sterilisasi":
                        nama = "Sterilisasi";
                        biaya = 700000;
                        break;

                    case "7":
                    case "usg":
                        nama = "USG";
                        biaya = 350000;
                        break;
                }

                totalLayanan += biaya;
                detailLayanan += "\n- " + nama + " = Rp" + biaya;
            }

            // PRODUK
            String detailProduk = "";
            int totalProduk = 0;

            produk = produk.replace("+", ",");

            String[] daftarProduk = produk.split(",");

            for (String p : daftarProduk) {

                p = p.trim();

                String namaInput = "";
                int jumlah = 1;

                if (p.contains("=")) {
                    String[] data = p.split("=");
                    namaInput = data[0].trim();
                    jumlah = Integer.parseInt(data[1].trim());

                } else if (p.toLowerCase().contains("x")) {
                    String[] data = p.toLowerCase().split("x");
                    namaInput = data[0].trim();
                    jumlah = Integer.parseInt(data[1].trim());

                } else {
                    namaInput = p.trim();
                }

                String namaProduk = "";
                int harga = 0;

                switch (namaInput.toLowerCase()) {

                    case "1":
                    case "makanan kucing":
                        namaProduk = "Makanan Kucing";
                        harga = 75000;
                        break;

                    case "2":
                    case "makanan anjing":
                        namaProduk = "Makanan Anjing";
                        harga = 95000;
                        break;

                    case "3":
                    case "vitamin hewan":
                        namaProduk = "Vitamin Hewan";
                        harga = 45000;
                        break;

                    case "4":
                    case "obat cacing":
                        namaProduk = "Obat Cacing";
                        harga = 35000;
                        break;

                    case "5":
                    case "shampo hewan":
                        namaProduk = "Shampo Hewan";
                        harga = 55000;
                        break;

                    case "6":
                    case "obat flu":
                        namaProduk = "Obat Flu";
                        harga = 40000;
                        break;

                    case "7":
                    case "antibiotik":
                        namaProduk = "Antibiotik";
                        harga = 85000;
                        break;

                    case "8":
                    case "obat kutu":
                        namaProduk = "Obat Kutu";
                        harga = 65000;
                        break;

                    case "9":
                    case "susu anak kucing":
                        namaProduk = "Susu Anak Kucing";
                        harga = 60000;
                        break;

                    case "10":
                    case "pasir kucing":
                        namaProduk = "Pasir Kucing";
                        harga = 50000;
                        break;

                    case "11":
                    case "kalung hewan":
                        namaProduk = "Kalung Hewan";
                        harga = 35000;
                        break;

                    case "12":
                    case "mainan hewan":
                        namaProduk = "Mainan Hewan";
                        harga = 25000;
                        break;

                    case "13":
                    case "obat telinga":
                        namaProduk = "Obat Telinga";
                        harga = 70000;
                        break;

                    case "14":
                    case "obat mata":
                        namaProduk = "Obat Mata";
                        harga = 65000;
                        break;

                    case "15":
                    case "pakan burung":
                        namaProduk = "Pakan Burung";
                        harga = 40000;
                        break;
                }

                int subtotal = harga * jumlah;
                totalProduk += subtotal;

                detailProduk += "\n- " + namaProduk +
                        " x" + jumlah +
                        " = Rp" + subtotal;
            }

            int totalBayar = totalLayanan + totalProduk;

            String hasil =
                    "\n======= STRUK KLINIK HEWAN =======" +
                    "\nTanggal : " + tanggal +
                    "\nPemilik : " + pemilik +
                    "\nNama Hewan : " + hewan +
                    "\nJenis Hewan : " + jenis +
                    "\nDokter : " + namaDokter +
                    "\n\nLAYANAN :" + detailLayanan +
                    "\n\nPRODUK :" + detailProduk +
                    "\n--------------------------------" +
                    "\nTotal Layanan : Rp" + totalLayanan +
                    "\nTotal Produk : Rp" + totalProduk +
                    "\nTOTAL BAYAR : Rp" + totalBayar +
                    "\n==================================";

            out.println(hasil);

            in.close();
            out.close();
            socket.close();
            server.close();

        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}

