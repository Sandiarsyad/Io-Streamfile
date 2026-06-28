package bagian2.bacatulis;

import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LatihanMandiriBacaTulis2 {
    public static void main(String[] args) throws IOException {

        // =============================================
        // BAGIAN 1: APPEND 2 nama hari ke "hari.txt"
        // true = mode append, isi lama TIDAK terhapus!
        // =============================================
        FileWriter penulis = new FileWriter("hari.txt", true); // <-- perhatikan "true"

        penulis.write("Sabtu\n");
        penulis.write("Minggu\n");

        penulis.close();
        System.out.println("2 nama hari berhasil ditambahkan!");

        // =============================================
        // BAGIAN 2: BACA dan TAMPILKAN semua isinya
        // =============================================
        System.out.println("\nIsi file hari.txt sekarang:");
        System.out.println("-----------------------------");

        BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"));
        String baris;

        while ((baris = pembaca.readLine()) != null) {
            System.out.println(baris);
        }

        pembaca.close();
    }
}