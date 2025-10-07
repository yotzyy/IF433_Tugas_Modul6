package week06.adhityo.id.ac.umn;


public class Barang {
 protected int id;
 protected String nama;
 protected double harga;
 protected int stok;
 
 public static int nextId = 1;

 public Barang(int id, String nama, double harga, int stok) {
     this.id = id;
     this.nama = nama;
     this.harga = harga;
     this.stok = stok;
 }

 public int getId() {
     return id;
 }

 public String getNama() {
     return nama;
 }

 public double getHarga() {
     return harga;
 }

 public int getStok() {
     return stok;
 }

 public void minusStok(int jumlah) {
     if (jumlah <= this.stok) {
         this.stok -= jumlah;
     }
 }
}