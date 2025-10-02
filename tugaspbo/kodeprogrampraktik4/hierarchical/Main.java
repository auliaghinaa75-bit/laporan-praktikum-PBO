public class Main {
    public static void main(String[] args) {
        // Objek Anggota
        Anggota a = new Anggota();
        a.nama = "Ghinaa";
        a.id = "A001";
        a.email = "ghinaa@example.com";
        a.jumlahPinjam = 3;

        a.login();
        a.pinjamBuku();
        a.lihatRiwayat();
        a.logout();

        System.out.println();

        // Objek Petugas
        Petugas p = new Petugas();
        p.nama = "Ayres";
        p.id = "P001";
        p.email = "ayres@example.com";
        p.jabatan = "Admin";

        p.login();
        p.kelolaBuku();
        p.verifikasi();
        p.logout();
    }
}
