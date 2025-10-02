class Animal {
    void sound() {
        System.out.println("Generic animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Woof Woof");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Meow Meow");
    }
}

public class OverridingDemo {
    public static void main(String[] args) {
        Animal dog = new Dog();  // polymorphism runtime
        Animal cat = new Cat();

        dog.sound();   // Woof Woof
        cat.sound();   // Meow Meow
    }
}
