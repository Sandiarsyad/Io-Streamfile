package tugas;

// Nama : Muhammad Sandi Arsyad
// NPM  : 2410010627

public class MainTugas {
    public static void main(String[] args) {

        // ================================================
        // BAGIAN 1: Array kategori (minimal 3, ukuran tetap)
        // ================================================
        String[] kategori = {"Elektronik", "Makanan", "Minuman", "Peralatan Rumah"};
        System.out.println("== Daftar Kategori ==");
        for (int i = 0; i < kategori.length; i++) {
            System.out.println((i + 1) + ". " + kategori[i]);
        }

        // ================================================
        // BAGIAN 2: Buat Gudang, tambah minimal 5 Barang,
        //           tampilkan, lalu simpan ke berkas
        // ================================================
        Gudang gudang = new Gudang("barang.txt");

        gudang.tambahBarang(new Barang("Laptop",      8500000.0, 10));
        gudang.tambahBarang(new Barang("Mouse",        150000.0, 50));
        gudang.tambahBarang(new Barang("Keyboard",     250000.0, 30));
        gudang.tambahBarang(new Barang("Mie Instan",     3500.0, 200));
        gudang.tambahBarang(new Barang("Air Mineral",    5000.0, 150));

        gudang.tampilkanSemua();
        gudang.simpanKeBerkas();

        // ================================================
        // BAGIAN 3: Buat Gudang baru, muat dari berkas,
        //           tampilkan, dan cetak total nilai
        // ================================================
        System.out.println("\n== Memuat Data dari Berkas ==");
        Gudang gudangBaru = new Gudang("barang.txt");
        gudangBaru.muatDariBerkas();
        gudangBaru.tampilkanSemua();

        System.out.println("\nTotal nilai persediaan: Rp" + gudangBaru.totalNilai());
    }
}
