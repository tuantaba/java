package interfaceTest;

interface Animal {
    void animalSound();
    void sleep();
    
}

class Pig implements Animal {
    public void animalSound() {
        System.out.println("The pig says: wee wee");
    }
    
    public void sleep() {
        System.out.println("Zzz");
    }
}

class Main {
    public static void main(String[] args) {
        Animal myPig = new Pig(); // Create a Pig object
        myPig.animalSound();
        myPig.sleep();
    }
}