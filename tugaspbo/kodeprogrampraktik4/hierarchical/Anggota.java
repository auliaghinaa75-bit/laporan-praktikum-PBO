public class Anggota extends Pengguna {
    int jumlahPinjam;

    void pinjamBuku() {
        System.out.println(nama + " meminjam buku. Total pinjaman: " + jumlahPinjam);
    }

    void lihatRiwayat() {
        System.out.println(nama + " melihat riwayat peminjaman.");
    }
}
