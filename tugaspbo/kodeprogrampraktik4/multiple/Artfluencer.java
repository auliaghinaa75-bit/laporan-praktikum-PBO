public class Artfluencer implements Seniman, Influencer {
    String platform;

    public Artfluencer(String platform) {
        this.platform = platform;
    }

    public void berkarya() {
        System.out.println("Berkarya dengan gaya: " + gaya);
    }

    public void endorse() {
        System.out.println("Melakukan endorse ke " + followers + " followers.");
    }

    public void viralKarya() {
        System.out.println("Karya menjadi viral di platform: " + platform);
    }
}
