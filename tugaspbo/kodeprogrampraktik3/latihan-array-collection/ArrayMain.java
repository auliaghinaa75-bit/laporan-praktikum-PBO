public class ArrayMain {

    public static String[] getDataNama() {
        String[] dataNama = new String[3];
        dataNama[0] = "Hueningkai";
        dataNama[1] = "Yeonjun";
        dataNama[2] = "Beomgyu";
        return dataNama;
    }

    public static void main(String[] args) {
        String[] daftarNama = {"Hueningkai", "Yeonjun", "Beomgyu"};
        System.out.println(daftarNama[1]);
        for (String nama : daftarNama) {
            System.out.println(nama);
        }

        String[] dataNama = getDataNama();
        for (String nama : dataNama) {
            System.out.println(nama);
        }
    }
}
