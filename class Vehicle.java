class Vehicle {
    String brand;
}

class Car extends Vehicle {
    String model; // Own instance member

    // Constructor to initialize both brand (inherited) and model (own)
    public Car(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }
}

class Codechef {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        Car car = new Car("Toyota", "Corolla");
 
        // Automatically calls Object class's toString() method
        System.out.println(vehicle);
        System.out.println(car);
    }
}