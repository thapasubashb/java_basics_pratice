package Polymorphism;

class Car {

    String model;
    int year;

    public Car(String model, int year) {
        this.model = model;
        this.year = year;
    }

    public boolean equals(Object obj) { // this method is there in object class but still we can override it and use it.
        Car that = (Car) obj;          // i am typeCasting the string and int vlaue inside the class so i am doing it like this.

        if (this.model.equals(that.model) && this.year == that.year) { // this is the comparision of 2 object's done here.
        //              ^                              ^          
        //              |                              |
          // for string we need to use equals to compare for int and other non-premitive we can use " == " only            
          
          return true;

        }
        return false;
    }

    @Override          
    public String toString() { 
    return "Car ka model " + model + " and year is " + year;
    }

}

public class LearnObjectClass {
    public static void main(String[] args) {
        Car obj1 = new Car("Honda", 2022);
        Car obj2 = new Car("Honda", 2022);
        System.out.println(obj1.equals(obj2));

    }
}
