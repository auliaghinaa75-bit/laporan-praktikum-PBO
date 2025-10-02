import java.util.ArrayList;

public class ArrayListMain {

    public static ArrayList<Integer> getNilaiUjian() {
        ArrayList<Integer> nilaiUjian = new ArrayList<>();
        nilaiUjian.add(90); // Hueningkai
        nilaiUjian.add(85); // Yeonjun
        nilaiUjian.add(88); // Beomgyu
        return nilaiUjian;
    }

    public static void main(String[] args) {
        ArrayList<Integer> nilaiUjian = getNilaiUjian();

        System.out.println("Output dari ArrayList:");
        for (int i = 0; i < nilaiUjian.size(); i++) {
            System.out.println("Nilai ke-" + (i + 1) + ": " + nilaiUjian.get(i));
        }
    }
}
