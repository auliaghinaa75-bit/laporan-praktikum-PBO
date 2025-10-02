// Interface
interface Flyable {
    void fly();
}

// Bird mengimplementasikan Flyable
class BirdWithFly extends Bird implements Flyable {

    BirdWithFly(String name, double wingSpan) {
        super(name, wingSpan);
    }

    @Override
    public void fly() {
        System.out.println(name + " terbang dengan sayap sepanjang " + wingSpan + " meter.");
    }
}
