package bagian1.berkas;

import java.io.File;
import java.io.IOException;

public class LatihanMandiriStreamdanFile3 {
    public static void main(String[] args) {
        // 1. Buat objek File "sementara.txt"
        File fileSementara = new File("sementara.txt");

        try {
            // 2. Buat file fisiknya dengan createNewFile()
            boolean dibuat = fileSementara.createNewFile();
            System.out.println("File berhasil dibuat: " + dibuat);

            // 3. Tampilkan status SEBELUM dihapus
            System.out.println("Sebelum dihapus - file ada: " + fileSementara.exists());

            // 4. Hapus file dengan delete()
            fileSementara.delete();

            // 5. Tampilkan status SESUDAH dihapus
            System.out.println("Sesudah dihapus - file ada: " + fileSementara.exists());

        } catch (IOException e) {
            System.out.println("Terjadi error: " + e.getMessage());
        }
    }
}