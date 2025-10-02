public class Main {
    public static void main(String[] args) {
        Mahasiswa m = new Mahasiswa();
        m.nama = "Ghinaa";
        m.umur = 19;
        m.sekolah = "Politeknik Negeri Indramayu";
        m.jurusan = "Teknik Informatika";

        m.perkenalan();  // dari Manusia
        m.belajar();     // dari Pelajar
        m.skripsi();     // dari Mahasiswa
    }
}
