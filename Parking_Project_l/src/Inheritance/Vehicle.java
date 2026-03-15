package Inheritance;

import Ex.Enterable;

public abstract class Vehicle implements Enterable {

    protected String plateNumber;
    protected String brand;
    protected static int vehicleCount = 0;

    public Vehicle(String plateNumber, String brand) {
        this.plateNumber = plateNumber;
        this.brand = brand;
        vehicleCount++;
    }

    public abstract double calculateParkingFee(int time);
    public abstract void displayInfo();

    public static int getVehicleCount() {
        return vehicleCount;
    }

    @Override
    public void logEntry(String time) {
        System.out.println("Vehicle " + plateNumber + " entered at " + time);
    }

    @Override
    public void logExit(String time) {
        System.out.println("Vehicle " + plateNumber + " exited at " + time);
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    @Override
    public String toString() {
        return "Plate: " + plateNumber + " | Brand: " + brand;
    }
}
