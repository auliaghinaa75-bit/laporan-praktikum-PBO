public class ResepMasakan {
    String nama;
    int durasi;

    void tampilkanResep() {
        System.out.println("Nama resep: " + nama);
        System.out.println("Durasi masak: " + durasi + " menit");
    }

    int hitungKalori() {
        // contoh nilai kalori berdasarkan durasi
        return durasi * 10;
    }
}
