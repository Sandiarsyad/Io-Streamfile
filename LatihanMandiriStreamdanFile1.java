package bagian1.berkas;

import java.io.File;

public class LatihanMandiriStreamdanFile1 {
    public static void main(String[] args) {
        // 1. Buat objek File yang menunjuk ke "laporan.txt"
        File file = new File("laporan.txt");

        // 2. Tampilkan apakah file tersebut ada
        System.out.println("File ada: " + file.exists());

        // 3. Tampilkan ukurannya dalam byte
        System.out.println("Ukuran file: " + file.length() + " byte");
    }
}