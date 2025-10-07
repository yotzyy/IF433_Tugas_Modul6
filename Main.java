package week06.adhityo.id.ac.umn;


import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Barang> daftarBarang = new ArrayList<>();
    static ArrayList<Order> daftarPesanan = new ArrayList<>();

    public static void main(String[] args) {
        seedData();
        
        int maxId = 0;
        for (Barang b : daftarBarang) {
            if (b.getId() > maxId) {
                maxId = b.getId();
            }
        }
        Barang.nextId = maxId + 1; 

        int pilihan = -1;
        while (pilihan != 0) {
            tampilkanMenuUtama();
            System.out.print("Pilihan : ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); 

            switch (pilihan) {
                case 1:
                    handlePesanBarang();
                    break;
                case 2:
                    handleLihatPesanan();
                    break;
                case 3:
                    handleBarangBaru();
                    break;
                case 0:
                    System.out.println("Terima kasih telah menggunakan aplikasi.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }
    
    public static void seedData() {
        daftarBarang.add(new Handphone(1, "Samsung S9+", 14499000, 10, "Hitam"));
        daftarBarang.add(new Handphone(2, "iPhone X", 17999000, 10, "Hitam"));
        daftarBarang.add(new Voucher(1, "Google Play", 20000, 100, 0.1));
    }

    public static void tampilkanMenuUtama() {
        System.out.println("\n|-----------------------------------------|");
        System.out.println("|------ Menu Toko Voucher & HP -------|");
        System.out.println("|-----------------------------------------|");
        System.out.println("1. Pesan Barang");
        System.out.println("2. Lihat Pesanan");
        System.out.println("3. Barang Baru");
        System.out.println("0. Keluar");
        System.out.println("|-----------------------------------------|");
    }

    public static void handleBarangBaru() {
        System.out.print("Voucher / Handphone (V/H): ");
        String tipe = scanner.nextLine();

        if (tipe.equalsIgnoreCase("H")) {
            System.out.print("Nama : ");
            String nama = scanner.nextLine();
            System.out.print("Harga : ");
            double harga = scanner.nextDouble();
            System.out.print("Stok : ");
            int stok = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Warna : ");
            String warna = scanner.nextLine();
            
            int newId = Barang.nextId++; 
            daftarBarang.add(new Handphone(newId, nama, harga, stok, warna));
            System.out.println("Handphone telah berhasil diinput");

        } else if (tipe.equalsIgnoreCase("V")) {
            System.out.print("Nama : ");
            String nama = scanner.nextLine();
            System.out.print("Harga : ");
            double harga = scanner.nextDouble();
            System.out.print("Stok : ");
            int stok = scanner.nextInt();
            System.out.print("PPN : ");
            double ppn = scanner.nextDouble();
            scanner.nextLine();

            int newId = Barang.nextId++;
            daftarBarang.add(new Voucher(newId, nama, harga, stok, ppn));
            System.out.println("Voucher telah berhasil diinput");
        } else {
            System.out.println("Tipe tidak valid.");
        }
    }
    

    public static void handlePesanBarang() {
        System.out.println("\nDaftar Barang Toko Voucher & HP");
        System.out.println("1. Handphone");
        System.out.println("2. Voucher");
        System.out.print("Pilihan: ");
        int pilihanTipe = scanner.nextInt();
        scanner.nextLine(); 

        System.out.println("\n--- Daftar Barang Tersedia ---");
        ArrayList<Barang> barangTampil = new ArrayList<>();
        for (Barang barang : daftarBarang) {
            if ((pilihanTipe == 1 && barang instanceof Handphone) || (pilihanTipe == 2 && barang instanceof Voucher)) {
                System.out.println("--------------------");
                System.out.println("ID    : " + barang.getId());
                System.out.print("Nama  : " + barang.getNama());
                if(barang instanceof Handphone){
                    Handphone hp = (Handphone) barang;
                    System.out.println(" " + hp.getWarna());
                } else {
                    System.out.println();
                }

                if(barang instanceof Voucher){
                    System.out.println("Nominal : " + (int)barang.getHarga());
                }

                System.out.println("Stok  : " + barang.getStok());

                if (barang instanceof Voucher) {
                    Voucher v = (Voucher) barang;
                    System.out.println("Harga : " + (int)v.getHargaJual());
                } else {
                    System.out.println("Harga : " + (int)barang.getHarga());
                }
                barangTampil.add(barang);
            }
        }
        System.out.println("--------------------");
        System.out.println("Ketik 0 untuk batal");
        System.out.print("Pesan Barang (ID) : ");
        int idBeli = scanner.nextInt();
        scanner.nextLine();

        if (idBeli == 0) return;

        Barang barangDipesan = null;
        for (Barang barang : barangTampil) {
            if (barang.getId() == idBeli) {
                barangDipesan = barang;
                break;
            }
        }

        if (barangDipesan == null) {
            System.out.println("ID Barang Tidak Sesuai Pilihan");
            return;
        }

        System.out.print("Masukkan Jumlah : ");
        int jumlah = scanner.nextInt();
        scanner.nextLine();

        if (jumlah <= 0 || jumlah > barangDipesan.getStok()) {
            System.out.println("Jumlah Barang Tidak Sesuai Stock");
            return;
        }

        double totalHarga;
        if (barangDipesan instanceof Voucher) {
            totalHarga = ((Voucher) barangDipesan).getHargaJual() * jumlah;
            System.out.printf("%d @ %s %.0f dengan harga %.0f\n", jumlah, barangDipesan.getNama(), barangDipesan.getHarga(), totalHarga);
        } else {
            totalHarga = barangDipesan.getHarga() * jumlah;
            System.out.printf("%d @ %s dengan total harga %.0f\n", jumlah, barangDipesan.getNama(), totalHarga);
        }

        System.out.print("Masukkan jumlah uang: ");
        double uang = scanner.nextDouble();
        scanner.nextLine();

        if (uang >= totalHarga) {
            barangDipesan.minusStok(jumlah);
            daftarPesanan.add(new Order(barangDipesan, jumlah));
            System.out.println("Berhasil dipesan");
        } else {
            System.out.println("Jumlah Uang Tidak Mencukupi");
        }
    }

    public static void handleLihatPesanan() {
        System.out.println("\nDaftar Pesanan Toko Multiguna");
        if (daftarPesanan.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        for (Order order : daftarPesanan) {
            Barang barang = order.getBarang();
            double total;
            System.out.println("--------------------");
            System.out.println("ID     : " + order.getId());
            System.out.print("Nama   : " + barang.getNama());
            if (barang instanceof Handphone){
                 System.out.println(" " + ((Handphone) barang).getWarna());
                 total = barang.getHarga() * order.getJumlah();
            } else { 
                System.out.printf(" %.0f\n", barang.getHarga());
                total = ((Voucher) barang).getHargaJual() * order.getJumlah();
            }
            
            System.out.println("Jumlah : " + order.getJumlah());
            System.out.println("Total  : " + (int)total);
        }
        System.out.println("--------------------");
    }
}