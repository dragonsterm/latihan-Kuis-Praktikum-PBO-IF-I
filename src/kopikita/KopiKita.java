/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kopikita;

import java.util.Scanner;

/**
 *
 * @author mahar
 */
public class KopiKita {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        boolean exit = false;
        int maxPesanan = 100;
        int jumlahPesanan = 0;
        Pelanggan[] daftarPelanggan = new Pelanggan[maxPesanan];
        PesananKopi[] daftarPesananKopi = new PesananKopi[maxPesanan];

        do {
            System.out.println("\n=== Sistem Kedai Kopi - KopiKita ===");
            System.out.println("1. Tambah Pesanan");
            System.out.println("2. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = sc.nextInt();
            sc.nextLine();
            switch (pilihan) {
                case 1:
                    System.out.println("--- Data Pelanggan ---");
                    System.out.print("Nama: ");
                    String nama = sc.nextLine();
                    System.out.print("Nomor Meja: ");
                    String nomorMeja = sc.nextLine();
                    
                    try {
                        if (!nomorMeja.matches("[0-9]+")) {
                            throw new DataPesananTidakValidException("Nomor meja hanya boleh berisi angka!");
                        }
                        System.out.println("--- Data Pesanan ---");
                        System.out.print("Harga Dasar : ");
                        int hargaDasar = sc.nextInt();
                        sc.nextLine();
                        
                        System.out.print("Jenis Kopi (1. Regular / 2. Spesial): ");
                        int jenisKopi = sc.nextInt();
                        sc.nextLine();
                        
                        PesananKopi pesanan;
                        if (jenisKopi == 1) {
                            pesanan = new KopiReguler(hargaDasar);     
                        } else {
                            pesanan = new KopiSpecial(hargaDasar);
                        }
                        
                        Pelanggan pelanggan = new Pelanggan(nama, nomorMeja);
                        daftarPelanggan[jumlahPesanan] = pelanggan;
                        daftarPesananKopi[jumlahPesanan] = pesanan;
                        jumlahPesanan++;
                        
                        System.out.println("[OK] Pesanan berhasil ditambahkan!");
                    } catch (DataPesananTidakValidException e) {
                        System.out.println("[ERROR] " + e.getMessage());
                    }
                    break;
                case 2:
                    exit = true;
                    break;
                default:
                    System.out.println("Pilihan Tidak Valid");
                    break;
            }
        } while (!exit);
        
        System.out.println("\n==== Rekap Pesanan ====");
        for (int i = 0; i < jumlahPesanan; i++) {
            Pelanggan p = daftarPelanggan[i];
            PesananKopi k = daftarPesananKopi[i];
            System.out.println("Pelanggan: " + p.getNama());
            System.out.println("Pesanan: " + k.getNamaKopi());
            System.out.println("Total: Rp." + k.hitungTotalHarga());
            if (k instanceof Refill) {
                ((Refill) k).cetakInfoRefill();
            } else {
                System.out.println("Refill: -");
            }
            System.out.println();
        }
    }
}
