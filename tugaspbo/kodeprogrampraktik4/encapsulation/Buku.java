// Modul: Buku.java
// Deskripsi: Kelas yang merepresentasikan data buku dalam sistem perpustakaan

public class Buku {
    // Access modifier: private
    private String judul;
    private String penulis;
    private boolean tersedia;

    // Non-access modifier: final (tidak bisa diubah setelah inisialisasi)
    private final String kodeBuku;

    // Non-access modifier: static (berlaku global untuk semua objek)
    private static int jumlahTotal = 0;

    // Konstruktor
    public Buku(String judul, String penulis, String kodeBuku) {
        this.judul = judul;
        this.penulis = penulis;
        this.kodeBuku = kodeBuku;
        this.tersedia = true; // default: tersedia saat dibuat
        jumlahTotal++;        // setiap objek baru, jumlah bertambah
    }

    // Getter
    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public String getKodeBuku() {
        return kodeBuku;
    }

    public static int getJumlahTotal() {
        return jumlahTotal;
    }

    // Setter
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    // Method: meminjam buku
    public void pinjam() {
        if (tersedia) {
            tersedia = false;
        }
    }

    // Method: mengembalikan buku
    public void kembalikan() {
        tersedia = true;
    }
}
