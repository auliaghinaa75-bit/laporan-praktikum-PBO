public class main {
    public static void main(String[] args) {
        Dog dog = new Dog("Buddy", "Bulldog");
        BirdWithFly bird = new BirdWithFly("Rio", 1.2);

        // Dog → dari abstract class Animal
        dog.eat();
        dog.makeSound();

        // BirdWithFly → gabungan abstract class & interface
        bird.eat();
        bird.makeSound();
        bird.fly();
    }
}
