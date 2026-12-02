package Abstraction;

public class Abstractclass {
    
    public static void main(String[] args) {
        System.out.println("this is an abstract concept");
    }
}
 abstract class Subash{// this are abstract class and now if i want to use i need to create an subclass and then i can access these methods
      abstract void hair();
      abstract void height();
      abstract void skin();
      abstract void IQ();
      abstract void personality();
 }

 
 class Tann extends Subash{

    void hair(){
        System.out.println("it black and light breown ");
    }
    void height(){
        System.out.println(" he is 5.9 feet");
    }

    void skin(){
        System.out.println("skin is fair");
    }

    void IQ(){
        System.out.println("IQ is better");
    }

    void personality(){
        System.out.println("personality is creative");
    }
    
       
 }