package BASIC;
public class NEW {
    int x=20;
    static int newA(String  name, int age) {
        // System.out.println("Greetings " + name + " with age " + age);
        return age + 10;
    }

    public static void main(String[] args) {
        System.out.println("Hello, World!");
        int _newA = newA("Tuan", 37);
        System.out.println(_newA);

        // Create an instance (object) of NEW to access the non-static variable x
        NEW myObject = new NEW();
        myObject.x = 60 ;

        for (int i = 0; i < 10; i ++) {
            System.out.println("i = " + (myObject.x + i ));
        }
    }
    
}
