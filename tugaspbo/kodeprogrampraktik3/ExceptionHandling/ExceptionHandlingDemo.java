import java.io.*;

public class ExceptionHandlingDemo {

    // Checked Exception: menggunakan throws
    public static void checkedExceptionMethod() throws IOException {
        throw new IOException("Ini adalah IOException (Checked)");
    }

    // Unchecked Exception: langsung dilempar
    public static void uncheckedExceptionMethod() {
        throw new ArithmeticException("Ini adalah ArithmeticException (Unchecked)");
    }

    // Contoh try-catch-finally
    public static void tryCatchFinallyExample() {
        try {
            int hasil = 10 / 0;
            System.out.println("Hasil: " + hasil);
        } catch (ArithmeticException e) {
            System.out.println("Catch: " + e.getMessage());
        } finally {
            System.out.println("Finally: Blok ini selalu dijalankan");
        }
    }

    // Contoh throw manual
    public static void throwExample(int usia) {
        if (usia < 18) {
            throw new IllegalArgumentException("Usia minimal harus 18 tahun");
        } else {
            System.out.println("Usia valid: " + usia);
        }
    }

    // Contoh NullPointerException
    public static void nullPointerExample() {
        String teks = null;
        try {
            System.out.println(teks.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException tertangkap: " + e.getMessage());
        }
    }

    // Contoh ArrayIndexOutOfBoundsException
    public static void arrayIndexExample() {
        int[] data = {1, 2, 3};
        try {
            System.out.println(data[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException tertangkap: " + e.getMessage());
        }
    }

    // Main method
    public static void main(String[] args) {
        System.out.println("=== try-catch-finally ===");
        tryCatchFinallyExample();

        System.out.println("\n=== throw ===");
        try {
            throwExample(15);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        System.out.println("\n=== unchecked exception ===");
        try {
            uncheckedExceptionMethod();
        } catch (ArithmeticException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        System.out.println("\n=== checked exception ===");
        try {
            checkedExceptionMethod();
        } catch (IOException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        System.out.println("\n=== NullPointerException ===");
        nullPointerExample();

        System.out.println("\n=== ArrayIndexOutOfBoundsException ===");
        arrayIndexExample();

        System.out.println("\nProgram selesai.");
    }
}
