package OverrideTest;

public class Animal {
    void animalSound() {
        System.out.println("The animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void animalSound() {
        System.out.println("The dog says: go go");
    }
}

class Main {
    public static void main(String[] args) {
        Animal myAnimal = new Animal();  // Create an Animal object
        Animal myDog = new Dog();  // Create a Dog object
        myAnimal.animalSound();
        myDog.animalSound();
    }
}