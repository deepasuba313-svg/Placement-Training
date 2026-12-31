package inheritance;

class Vehicle {
    String brand = "Toyota";
    int speed = 120;

    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {
    String model = "Innova";

    void displayCarDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Model: " + model);
    }
}

public class Main3 {
    public static void main(String[] args) {

        Car obj = new Car();

        obj.start();
        obj.displayCarDetails();
    }
}
