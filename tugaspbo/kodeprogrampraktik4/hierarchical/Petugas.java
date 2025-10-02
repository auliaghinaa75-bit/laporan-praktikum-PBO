public class Petugas extends Pengguna {
    String jabatan;

    void kelolaBuku() {
        System.out.println(nama + " (" + jabatan + ") sedang mengelola buku.");
    }

    void verifikasi() {
        System.out.println(nama + " memverifikasi data anggota.");
    }
}
