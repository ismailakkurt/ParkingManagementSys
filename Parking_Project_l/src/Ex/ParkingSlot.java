package Ex;

import Inheritance.Vehicle;

public class ParkingSlot {

    private String slotID;
    private Vehicle vehicle;

    public ParkingSlot(String slotID) {
        this.slotID = slotID;
    }

    public boolean isOccupied() {
        return vehicle != null;
    }

    public void assignVehicle(Vehicle v) {
        vehicle = v;
    }

    public void removeVehicle() {
        vehicle = null;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getSlotID() {
        return slotID;
    }
}
