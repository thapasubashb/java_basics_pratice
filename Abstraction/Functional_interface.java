
package Abstraction;

public class Functional_interface {

    SuperInterface obj2 = new SuperInterface() {
        @Override
        public void hello() {
        }
    };

    SuperInterface obj3 = () -> {
        System.out.println("Hello");
    };

    public static void main(String[] args) {

        vikas obj4 = (int a) -> {
            System.out.println("This will return the age value: " + a);
            return a;
        };

        int result = obj4.age(21);

        System.out.println(result);
    }
}

@FunctionalInterface
interface SuperInterface {
    void hello();
}

@FunctionalInterface
interface vikas {
    int age(int a);
}
