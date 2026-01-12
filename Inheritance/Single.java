package Inheritance;

class Vehicle {
    Vehicle(String type) {
        System.out.println("This is a " + type + " Vehicle");
    }

    public void honk() {
        System.out.println("Bhroom Bhroom Bhroom !!!");
    }
}

// Subclass
class Car extends Vehicle {
    Car(String brand, String type) {
        super(type);
        System.out.println("This Vehicle is Car of " + brand + "brand. ");
    }
}

public class Single {
    public static void main(String[] args) {
        Car volvo = new Car("Porche", "4WD");
        volvo.honk();
    }

}
