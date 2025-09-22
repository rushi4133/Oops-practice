/**instructions:

Create a Vehicle Class:
 This will be your parent class.
 It should have private variables for brand (String) and speed (int).
 Implement Encapsulation by creating public getter and setter methods for these variables.
 Add a public method called drive() that prints: The vehicle is moving.
 Create Car and Motorcycle Classes:
 These will be your child classes.
 Use Inheritance so that both Car and Motorcycle extend the Vehicle class.
 Add a unique private variable to the Car class, for example, numberOfDoors (int), with its own getter and setter.
 Add a unique private variable to the Motorcycle class, for example, hasSidecar (boolean), with its own getter and setter.
 In the Car class, Override the drive() method to print: The car is driving with [number of doors] doors.
 In the Motorcycle class, Override the drive() method to print: The motorcycle is driving.
 Create a Main Class:
 In your main method, create a Car object and a Motorcycle object.
 Set their properties using the setter methods.
 Call the drive() method for both objects to demonstrate Polymorphism
 **/

public class Vehicle {

    private String brand;
    private int speed;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void drive() {
        System.out.println("The vehicle is moving.");
    }
}