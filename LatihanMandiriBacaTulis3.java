package bagian2.bacatulis;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LatihanMandiriBacaTulis3 {
    public static void main(String[] args) throws IOException {

        BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"));

        String baris;
        int jumlahBaris = 0; // counter baris

        while ((baris = pembaca.readLine()) != null) {
            jumlahBaris++; // tambah 1 setiap kali ada baris yang terbaca
        }

        pembaca.close();

        System.out.println("Jumlah baris dalam hari.txt: " + jumlahBaris);
    }
}