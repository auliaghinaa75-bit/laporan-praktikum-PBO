class Animal {
    // Overloading di superclass
    void sound() {
        System.out.println("Generic animal sound");
    }

    void sound(int times) {
        for (int i = 0; i < times; i++) {
            System.out.println("Animal sound");
        }
    }
}

class Dog extends Animal {
    // Override method sound()
    @Override
    void sound() {
        System.out.println("Woof Woof");
    }

    // Overloading tambahan di subclass
    void sound(String owner) {
        System.out.println("Dog barks at owner: " + owner);
    }
}

class Cat extends Animal {
    // Override method sound()
    @Override
    void sound() {
        System.out.println("Meow Meow");
    }

    // Overloading tambahan di subclass
    void sound(double pitch) {
        System.out.println("Cat meows at pitch: " + pitch);
    }
}

public class PolymorphismDemo {
    public static void main(String[] args) {
        // --- Overloading (compile-time) ---
        System.out.println("=== Overloading ===");
        Animal a = new Animal();
        a.sound();       // tanpa parameter
        a.sound(2);      // parameter int

        // --- Overriding (runtime) ---
        System.out.println("\n=== Overriding ===");
        Animal dog = new Dog();
        Animal cat = new Cat();

        dog.sound();    // Woof Woof
        cat.sound();    // Meow Meow

        // --- Overloading di subclass ---
        System.out.println("\n=== Overloading in Subclass ===");
        Dog d = new Dog();
        d.sound("Ghina");

        Cat c = new Cat();
        c.sound(5.5);
    }
}
