package week06.adhityo.id.ac.umn;

public class Order {
    private String id;
    private Barang barang; 
    private int jumlah;
    
    private static int handphoneOrderCount = 0;
    private static int voucherOrderCount = 0;

    public Order(Barang barang, int jumlah) {
        this.barang = barang;
        this.jumlah = jumlah;
        this.id = generateId();
    }

    private String generateId() {
        if (this.barang instanceof Handphone) {
            return "OH" + handphoneOrderCount++;
        } else if (this.barang instanceof Voucher) {
            return "OV" + voucherOrderCount++;
        }
        return "ORD" + (handphoneOrderCount + voucherOrderCount);
    }

    public String getId() {
        return id;
    }

    public Barang getBarang() {
        return barang;
    }

    public int getJumlah() {
        return jumlah;
    }
}