package bagian2.bacatulis;

import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LatihanMandiriBacaTulis1 {
    public static void main(String[] args) throws IOException {
        // =============================================
        // BAGIAN 1: TULIS 5 nama hari ke "hari.txt"
        // =============================================
        FileWriter penulis = new FileWriter("hari.txt");

        penulis.write("Senin\n");
        penulis.write("Selasa\n");
        penulis.write("Rabu\n");
        penulis.write("Kamis\n");
        penulis.write("Jumat\n");

        penulis.close(); // WAJIB ditutup agar data tersimpan!
        System.out.println("5 nama hari berhasil ditulis ke hari.txt");

        // =============================================
        // BAGIAN 2: BACA dan TAMPILKAN isi "hari.txt"
        // =============================================
        System.out.println("\nIsi file hari.txt:");
        System.out.println("-------------------");

        BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"));
        String baris;

        while ((baris = pembaca.readLine()) != null) {
            System.out.println(baris);
        }

        pembaca.close();
    }
}