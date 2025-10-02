public class Kelelawar extends Mamalia implements Terbang {
    String habitat;

    void ekolokasi() {
        System.out.println(nama + " menggunakan ekolokasi di habitat: " + habitat);
    }

    public void terbang() {
        System.out.println(nama + " terbang di malam hari.");
    }
}
