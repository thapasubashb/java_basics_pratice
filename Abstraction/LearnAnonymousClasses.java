
package Abstraction;

public class LearnAnonymousClasses {

    // class InnerClass extends OuterClass {
    // }

    OuterClass ob = new OuterClass() {// this is how you Create an Anonymouse Class without giving any name to the
                                      // class in an nested class

        
         void sing() {
            System.out.println("i am singing from the inner class");
        }
    };

        
    Super s = new Super(){
            
       public void better(){
            System.out.println("this is how anynonomus");

        }

        };

    public static void main(String[] args) {
        new LearnAnonymousClasses().ob.sing(); // this is how you will print the method from the inner class that don't have an name.

    }
}

class OuterClass { // class and we will make an Anonymous class which is basically an subclass
                   // wihtout any claa name.
    public void outerMethod() {
    }
    void sing() {
    }
}

interface Super{
    public void better();
}