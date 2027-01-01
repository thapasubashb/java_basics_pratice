
package Exception_handling;

public class Basic_example {

    public static void main(String[] args) {
        
        int a[] = new int[7];  // now the size is 7  and if i try to ask the 8th element it will give exception error
         
        System.out.println(a[8]); // it gives this error (  java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 7 )

        // after this above error it won't execute the  lines below it , it will stop there only

        System.out.println("hello see this line own't get printed");

    }

    
}