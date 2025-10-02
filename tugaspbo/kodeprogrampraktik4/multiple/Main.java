public class Main {
    public static void main(String[] args) {
        Artfluencer a = new Artfluencer("Instagram");

        a.berkarya();      // dari interface Seniman
        a.endorse();       // dari interface Influencer
        a.viralKarya();    // method tambahan dari class Artfluencer
    }
}
