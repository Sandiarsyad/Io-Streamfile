package tugas;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Gudang {

    private ArrayList<Barang> daftar = new ArrayList<>();
    private String namaBerkas;

    public Gudang(String namaBerkas) {
        this.namaBerkas = namaBerkas;
    }

    // Menambah satu barang ke daftar
    public void tambahBarang(Barang barang) {
        daftar.add(barang);
        System.out.println("Barang '" + barang.getNama() + "' berhasil ditambahkan.");
    }

    // Menampilkan semua barang beserta nomor urut
    public void tampilkanSemua() {
        System.out.println("\n== Daftar Barang di Gudang ==");
        if (daftar.isEmpty()) {
            System.out.println("Gudang masih kosong.");
            return;
        }
        for (int i = 0; i < daftar.size(); i++) {
            System.out.println((i + 1) + ". " + daftar.get(i).info());
        }
    }

    // Menyimpan seluruh barang ke berkas teks, satu barang per baris
    public void simpanKeBerkas() {
        try (PrintWriter penulis = new PrintWriter(new FileWriter(namaBerkas))) {
            for (Barang b : daftar) {
                penulis.println(b.keBaris()); // format: nama;harga;stok
            }
            System.out.println("\nData barang berhasil disimpan ke " + namaBerkas);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan: " + e.getMessage());
        }
    }

    // Membaca kembali data barang dari berkas ke dalam ArrayList
    public void muatDariBerkas() {
        daftar.clear();
        try (BufferedReader pembaca = new BufferedReader(new FileReader(namaBerkas))) {
            String baris;
            while ((baris = pembaca.readLine()) != null) {
                String[] bagian = baris.split(";");
                if (bagian.length == 3) {
                    String nama  = bagian[0];
                    double harga = Double.parseDouble(bagian[1]); // String -> double
                    int stok     = Integer.parseInt(bagian[2]);   // String -> int
                    daftar.add(new Barang(nama, harga, stok));
                }
            }
            System.out.println("Data barang berhasil dimuat dari " + namaBerkas);
        } catch (IOException e) {
            System.out.println("Gagal memuat: " + e.getMessage());
        }
    }

    // Menjumlahkan total nilai stok dari seluruh barang (harga x stok)
    public double totalNilai() {
        double total = 0;
        for (Barang b : daftar) {
            total += b.getHarga() * b.getStok();
        }
        return total;
    }
}