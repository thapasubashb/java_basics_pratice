package Exception_handling;

public class Try_Catch_Example {
    public static void main(String[] args) {

        int[] a = new int[5];

        System.out.println(a[2]);

        try {
            System.out.println(a[7]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("we got an error that we could not access the index that don't exists");
        }

        System.out.println("now this line is getting printed see if we didn't use try-catch then we couldn't get this");
        System.out.println(2 + 3);
        a[0] = 80;
        System.out.println(a[0]);
    }

}
