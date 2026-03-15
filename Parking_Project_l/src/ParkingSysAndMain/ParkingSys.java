package ParkingSysAndMain;

import java.util.ArrayList;
import Inheritance.Vehicle;

public class ParkingSys {

    private static ArrayList<Vehicle> list = new ArrayList<>();

    public static boolean addVehicle(Vehicle v) {
        for (Vehicle x : list) {
            if (x.getPlateNumber().equalsIgnoreCase(v.getPlateNumber()))
                return false;
        }
        list.add(v);
        return true;
    }

    public static boolean removeVehicle(String plate) {
        for (Vehicle v : list) {
            if (v.getPlateNumber().equalsIgnoreCase(plate)) {
                list.remove(v);
                return true;
            }
        }
        return false;
    }

    public static Vehicle search(String plate) {
        for (Vehicle v : list) {
            if (v.getPlateNumber().equalsIgnoreCase(plate))
                return v;
        }
        return null;
    }

    public static String displayAll() {
        if (list.isEmpty())
            return "Parking area is empty";

        String s = "";
        for (Vehicle v : list) {
            s += v.toString() + "\n------------------\n";
        }
        return s;
    }

    public static String[] getPlates() {
        String[] arr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i).getPlateNumber();
        }
        return arr;
    }
}
