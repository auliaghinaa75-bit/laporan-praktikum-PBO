public class Main {
    public static void main(String[] args) {
        ResepKue kue = new ResepKue();
        kue.nama = "Brownies Coklat";
        kue.durasi = 40;
        kue.jenisTepung = "Tepung Terigu";
        kue.topping = "Coklat Leleh";

        kue.tampilkanResep();         // dari superclass
        System.out.println("Kalori: " + kue.hitungKalori()); // dari superclass
        kue.panggang();               // dari subclass
    }
}
