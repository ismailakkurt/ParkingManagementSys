package Inheritance;

public class Car extends Vehicle {

    private int passengerCapacity;

    public Car(String plateNumber, String brand, int passengerCapacity) {
        super(plateNumber, brand);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public double calculateParkingFee(int time) {
        return time * 50;
    }

    @Override
    public void displayInfo() {
        System.out.println("CAR - " + plateNumber);
    }

    @Override
    public String toString() {
        return "Car | " + super.toString() + " | Passengers: " + passengerCapacity;
    }
}
