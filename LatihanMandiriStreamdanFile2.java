package bagian1.berkas;

import java.io.File;

public class LatihanMandiriStreamdanFile2 {
    public static void main(String[] args) {
        // 1. Buat objek File yang menunjuk ke folder "arsip"
        File folder = new File("arsip");

        // 2. Coba buat foldernya dengan mkdir()
        boolean berhasil = folder.mkdir();

        // 3. Tampilkan hasilnya
        if (berhasil) {
            System.out.println("Folder 'arsip' berhasil dibuat!");
        } else {
            System.out.println("Gagal membuat folder. Mungkin sudah ada.");
        }
    }
}