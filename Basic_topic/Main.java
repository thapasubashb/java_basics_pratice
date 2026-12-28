
package Basic_topic;

public class Main {
    public static void main(String[] args) {
        Student s = new Student("Priya", 1042);  // ← 1. You write this line
        System.out.println(s.name + " " + s.rollNo);
    }
}

class Student {
    String name;      // ← 4. gets "Priya"
    int rollNo;       // ← 5. gets 1042

    Student(String name, int rollNo) {  // ← 2. JVM jumps HERE
        this.name = name;              //    parameter → field
        this.rollNo = rollNo;
    }                                  // ← 3. finishes, jumps BACK
}   