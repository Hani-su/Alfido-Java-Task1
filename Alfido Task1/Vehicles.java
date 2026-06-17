// Parent class (superclass)
class Vehicle {
    protected String name;

    public Vehicle(String name) {
        this.name = name;
    }

    // Method to be overridden
    public void move() {
        System.out.println(name + " is moving...");
    }

    public void showInfo() {
        System.out.println("Vehicle name: " + name);
    }
}

// Child class 1
class Car extends Vehicle {
    private int doors;

    public Car(String name, int doors) {
        super(name);          // call parent constructor
        this.doors = doors;
    }

    // Overriding move() -> polymorphism
    @Override
    public void move() {
        System.out.println(name + " (car) is driving on the road with " + doors + " doors.");
    }
}

// Child class 2
class Bicycle extends Vehicle {
    private boolean hasGear;

    public Bicycle(String name, boolean hasGear) {
        super(name);
        this.hasGear = hasGear;
    }

    // Overriding move() -> polymorphism
    @Override
    public void move() {
        if (hasGear) {
            System.out.println(name + " (bicycle) is moving with gears.");
        } else {
            System.out.println(name + " (bicycle) is moving without gears.");
        }
    }
}

// Main class
public class Vehicles {
    public static void main(String[] args) {
        // Objects of child classes, referenced as parent type (polymorphism)
        Vehicle v1 = new Car("Honda City", 4);
        Vehicle v2 = new Bicycle("Hero Ranger", true);

        // Polymorphic method calls
        v1.showInfo();
        v1.move();

        System.out.println();

        v2.showInfo();
        v2.move();
    }
}