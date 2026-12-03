
package Abstraction;

public class Abstract {
    public static void main(String[] args) {
        // Vechile v1 = new Vechile(); // see you are getting an error because you can't create.
        
        bike b = new bike(); // now we are able to create the class and objects also due to subclass things
                             // by the below example.
        b.speed();
        b.slow(2);
        b.honk(); // it wil print from parent abstract class only but we can override also.

    }
}

// class
abstract class Vechile { // when i use abstract keyword then we can create an object of this class but we can use the child of this class

    abstract void speed();// i can just do this only not use flower breacket and just create like this only because abstract can't have body          
    abstract int slow(int a);
    void honk(){
        System.out.println("i can create normal methods and call them from the extended class itself don't need to override, but if i want i can also");
    }
    abstract void gair();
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
    void gair(){
        System.out.println("it has 6");
    }
}


  abstract class If_you_make_even_one_method_inisde_the_class_as_abstract_you_need_to_make_the_whole_class_abstract{

    void jon(){
        System.out.println("this is an class without abstract method");
    }

    abstract int jack(); //due to this method i need to make this class as abstract or else it will through an error.
}