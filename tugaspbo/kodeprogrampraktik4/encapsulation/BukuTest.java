// Modul: BukuTest.java
// Deskripsi: Kelas untuk menguji fungsionalitas dari kelas Buku

public class BukuTest {
    public static void main(String[] args) {
        // Membuat objek buku
        Buku buku1 = new Buku("Java Dasar", "Ghinaa", "BK001");
        Buku buku2 = new Buku("OOP Lanjut", "Ghinaa", "BK002");

        // Menampilkan data awal buku1
        System.out.println("=== DATA BUKU 1 ===");
        System.out.println("Judul Buku       : " + buku1.getJudul());
        System.out.println("Penulis Buku     : " + buku1.getPenulis());
        System.out.println("Kode Buku        : " + buku1.getKodeBuku());
        System.out.println("Status Buku      : " + (buku1.isTersedia() ? "Tersedia" : "Tidak Tersedia"));

        // Meminjam buku1
        buku1.pinjam();
        System.out.println("\nSetelah dipinjam...");
        System.out.println("Status Buku      : " + (buku1.isTersedia() ? "Tersedia" : "Tidak Tersedia"));

        // Mengembalikan buku1
        buku1.kembalikan();
        System.out.println("\nSetelah dikembalikan...");
        System.out.println("Status Buku      : " + (buku1.isTersedia() ? "Tersedia" : "Tidak Tersedia"));

        // Menampilkan jumlah total buku
        System.out.println("\nJumlah Total Buku: " + Buku.getJumlahTotal());
    }
}
