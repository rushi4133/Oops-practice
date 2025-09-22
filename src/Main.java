public class Main {

    public static void main(String[] args) {
        // Create an object of the Car class
        Car myCar = new Car();
        myCar.setBrand("Honda");
        myCar.setSpeed(120);
        myCar.setNumberOfDoors(4);

        // Create an object of the Motorcycle class
        Motorcycle myMotorcycle = new Motorcycle();
        myMotorcycle.setBrand("Yamaha");
        myMotorcycle.setSpeed(100);
        myMotorcycle.setHasSidecar(false);

        // Demonstrate Polymorphism by calling the overridden methods
        System.out.println("My Car:");
        System.out.println("Brand: " + myCar.getBrand());
        System.out.println("Speed: " + myCar.getSpeed());
        myCar.drive();
        System.out.println("----------");

        System.out.println("My Motorcycle:");
        System.out.println("Brand: " + myMotorcycle.getBrand());
        System.out.println("Speed: " + myMotorcycle.getSpeed());
        myMotorcycle.drive();
    }
}