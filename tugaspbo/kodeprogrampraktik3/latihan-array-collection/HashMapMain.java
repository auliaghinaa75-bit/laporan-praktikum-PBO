import java.util.ArrayList;
import java.util.HashMap;

public class HashMapMain {

    public static void main(String[] args) {
        String[] namaMahasiswa = ArrayMain.getDataNama();
        ArrayList<Integer> nilaiUjian = ArrayListMain.getNilaiUjian();

        HashMap<String, Integer> nilaiAkhir = new HashMap<>();
        for (int i = 0; i < namaMahasiswa.length; i++) {
            nilaiAkhir.put(namaMahasiswa[i], nilaiUjian.get(i));
        }

        System.out.println("Output dari HashMap:");
        for (String nama : nilaiAkhir.keySet()) {
            System.out.println("Nama: " + nama + ", Nilai: " + nilaiAkhir.get(nama));
        }
    }
}
