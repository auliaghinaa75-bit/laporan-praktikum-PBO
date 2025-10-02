// Abstract Class
abstract class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    // Abstract method → wajib diisi subclass
    abstract void eat();
    abstract void makeSound();
}

// Subclass Dog
class Dog extends Animal {
    String breed;

    Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    @Override
    void eat() {
        System.out.println(name + " makan tulang.");
    }

    @Override
    void makeSound() {
        System.out.println(name + " menggonggong: Woof woof!");
    }
}

// Subclass Bird (sementara hanya turunan dari Animal)
class Bird extends Animal {
    double wingSpan;

    Bird(String name, double wingSpan) {
        super(name);
        this.wingSpan = wingSpan;
    }

    @Override
    void eat() {
        System.out.println(name + " makan biji-bijian.");
    }

    @Override
    void makeSound() {
        System.out.println(name + " berkicau: Tweet tweet!");
    }
}
