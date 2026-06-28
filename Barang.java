package tugas;

public class Barang {
    // Atribut
    private String nama;
    private double harga;
    private int stok;

    // Constructor
    public Barang(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Format untuk disimpan ke file: nama;harga;stok
    public String keBaris() {
        return nama + ";" + harga + ";" + stok;
    }

    // Tampilkan info barang
    public String info() {
        return nama + " | Harga: Rp" + harga + " | Stok: " + stok;
    }
}