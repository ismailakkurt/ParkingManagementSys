package Inheritance;

public class Motorcycle extends Vehicle {

    private int helmetCount;

    public Motorcycle(String plateNumber, String brand, int helmetCount) {
        super(plateNumber, brand);
        this.helmetCount = helmetCount;
    }

    @Override
    public double calculateParkingFee(int time) {
        return time * 30;
    }

    @Override
    public void displayInfo() {
        System.out.println("MOTORCYCLE - " + plateNumber);
    }

    @Override
    public String toString() {
        return "Motorcycle | " + super.toString() + " | Helmets: " + helmetCount;
    }
}
