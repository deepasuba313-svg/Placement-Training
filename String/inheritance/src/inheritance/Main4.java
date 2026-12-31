package inheritance;

class Person {
    String name = "Deepa";
    int age = 20;
}

class Student extends Person {
    int rollNo = 101;
    int marks = 95;

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);
    }
}

public class Main4 {
    public static void main(String[] args) {

        Student obj = new Student();

        obj.displayDetails();
    }
}
