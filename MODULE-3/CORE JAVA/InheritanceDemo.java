
class Animal {
    public void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Bark");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Animal genericAnimal = new Animal();
        Dog myDog = new Dog();

        System.out.print("Base Class Animal: ");
        genericAnimal.makeSound();

        System.out.print("Subclass Dog: ");
        myDog.makeSound();
    }
}