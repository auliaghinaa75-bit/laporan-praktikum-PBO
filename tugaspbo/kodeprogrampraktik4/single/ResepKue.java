public class ResepKue extends ResepMasakan {
    String jenisTepung;
    String topping;

    void panggang() {
        System.out.println("Kue dipanggang dengan tepung: " + jenisTepung);
        System.out.println("Topping: " + topping);
    }
}
