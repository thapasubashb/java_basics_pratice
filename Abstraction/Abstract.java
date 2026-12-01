
package Abstraction;

public class Abstract {
    public static void main(String[] args) {
        // Vechile v1 = new Vechile(); // see you are getting an error because you can't create.
        
        bike b = new bike(); // now we are able to create the class and objects also due to subclass things
                             // by the below example.

        b.speed();
        b.slow(2);

    }
}

// class
abstract class Vechile { // when i use abstract keyword then we can create an object of this class but we can use the child of this class

    abstract void speed();// i can just do this only not use flower breacket and just create like this only because abstract can't have body          
    abstract int slow(int a);
}

// subclass
class bike extends Vechile { // i can use abstract class like this by creating subclass and writing the same
                             // methods agian then using them
    void speed() {
        System.out.println("car is fast");
    }

    int slow(int j) {
        System.out.println("car is slow");
        return j;
    }
}
