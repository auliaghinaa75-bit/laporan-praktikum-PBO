public class Main {
    public static void main(String[] args) {
        Kelelawar k = new Kelelawar();
        k.nama = "Koko";
        k.umur = 3;
        k.jenisBulu = "Halus";
        k.habitat = "Gua";

        k.makan();       // dari Hewan
        k.menyusui();    // dari Mamalia
        k.terbang();     // dari interface Terbang
        k.ekolokasi();   // method khusus Kelelawar
    }
}
