package Abstraction;

public class Interface_concept {
    public static void main(String[] args) {
        System.out.println("this is now interfaces works");
        // Animal a = new Animal(); // we can't create and animal obj directly we need
        // to create an subclass and implement it then we can.

        Cow c = new Cow();
        c.dog();
        c.cat();
        c.walk();
        c.sit();
        c.me();
        Animal l = new Lion();
        l.dog();
        l.cat();
        l.me();

    }

}

interface Animal {

    public abstract void dog(); // its not compulsory to write public and abstract becasue it will be defaultly
                                // present in every methods in
                                // interfaces so you can write normally or anyway you are comfortable at.

    void cat();

    default void me() { // now it won't show the redline because i have used default keyword and don't
                        // need to create in everyclass
                        // i can override only in those class which i need
        System.out.println("hiiiiii");
    }
}

interface human {
    void walk();

    void sit();
}

class Cow implements Animal, human {// this is who i can implement more then i interface in 1 single class, which is
                                    // not possible in abstract class

    public void dog() { // there in this class we need to add public keyword because this is not
                        // interface its an normal subclass.
        System.out.println("its an dog");
    }

    public void cat() {
        System.out.println("its an cat");
    }

    public void walk() {
        System.out.println("walking");
    }

    public void sit() {
        System.out.println("sitting");
    }
}

class Lion implements Animal {
    public void dog() {
        System.out.println("its annnnnn dog");
    }

    public void cat() {
        System.out.println("its annnnnn cat");
    }

     public void me(){
        System.out.println(" now i have changed the default thing");
    }
}