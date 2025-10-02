class Animal {
    // Overloading: method sama, parameter berbeda
    void sound() {
        System.out.println("Generic animal sound");
    }

    void sound(String type) {
        System.out.println("Sound of " + type);
    }

    void sound(int times) {
        for (int i = 0; i < times; i++) {
            System.out.println("Animal sound");
        }
    }
}

public class OverloadingDemo {
    public static void main(String[] args) {
        Animal a = new Animal();
        a.sound();             // tanpa parameter
        a.sound("Lion");       // parameter String
        a.sound(3);            // parameter int
    }
}
