// File: view/BukuView.java
package view;

import model.Buku;

public class BukuView {
    public static void main(String[] args) {
        Buku buku = new Buku();
        buku.judul = "Pemrograman Java Modular";
        buku.penulis = "Ghinaa";

        System.out.println("Judul: " + buku.judul);
        System.out.println("Penulis: " + buku.penulis);
    }
}
