package week12.wed;

import java.util.ArrayList;
import java.util.Collections;
// TODO 4c (if ahead): import java.util.Collections;

// POINT: a concrete child must implement each abstract method or inherit an implementation.
//        An interface is a list of methods any class can promise to have, whatever its parent.
// ASK:   "Why does chargeAll take an ArrayList<Chargeable>, not an ArrayList<Vehicle>?"
// HOW:   finish each TODO, then uncomment that section below and run this file.
//        Compare your console with the expected output in the LMS lesson.

public class FleetReview {

    // TODO 3a: write  static void chargeAll(ArrayList<Chargeable> items, int percent)  here.
    //          First print a header like  "Charging 2 items: +30%"  (use items.size()).
    //          Then, for each item: charge it by percent, and print it like  "2023 Segway scooter: 100%"
    static void chargeAll(ArrayList<Chargable> items, int percent) {
        System.out.println("Charging " + items.size() + " items: 30%");
        for (Chargable item : items) {
            item.charge(percent);
            System.out.println(item.toString() + ": " + item.getBatteryPercent() + "%");
        }
    }

    public static void main(String[] args) {

        // ===== Section 1: abstract classes =====
        System.out.println("--- 1. Abstract classes ---");
        // PREDICT: what happens to this line after TODO 1?

        // After TODO 1, delete the two lines above and uncomment the next 6 lines.
        Vehicle car = new Car("Toyota", 2022, 4);          // a Vehicle variable is still fine
        Vehicle truck = new Truck("Volvo", 2020, 12);
        Vehicle ev = new ElectricCar("Tesla", 2024, 4, 500);
        System.out.println(car.describe());               // describe() is written once, in Vehicle
        System.out.println(truck.describe());
        System.out.println(ev.describe());

        // SPOT THE BUG: in Truck.java, comment out maxSpeed() (the one with no parameters) and compile.

        // ===== Section 2: interfaces =====
        System.out.println("--- 2. Interfaces ---");
        // After TODO 2, uncomment the next 8 lines.
        ElectricCar tesla = new ElectricCar("Tesla", 2024, 4, 500);
        ElectricScooter scooter = new ElectricScooter("Segway", 2023);
        tesla.charge(60);
        scooter.charge(80);
        scooter.charge(50);                               // PREDICT: what is the scooter's battery now?
        System.out.println(tesla + ": " + tesla.getBatteryPercent() + "%");
        System.out.println(scooter + ": " + scooter.getBatteryPercent() + "%");
        System.out.println(scooter.describe());           // ElectricScooter never wrote describe()

        // SPOT THE BUG: in ElectricScooter, delete  public  from charge(...) and compile.

        // ===== Section 3: an interface as a parameter type =====
        System.out.println("--- 3. An interface as a parameter type ---");
        // TODO 3b: make an ArrayList<Chargeable> named plugs. Add tesla and scooter to it.
        //          Then call  chargeAll(plugs, 30);
        //          PREDICT first: the Tesla is at 60% and the scooter at 100%. What prints?
        ArrayList<Chargable> plugs = new ArrayList<>();
        plugs.add(tesla);
        plugs.add(scooter);
        chargeAll(plugs, 30);

        // SPOT THE BUG: add  plugs.add(new Truck("Volvo", 2020, 12));  and compile.
        // SPOT THE BUG: inside chargeAll's loop, add  System.out.println(item.maxSpeed());  and compile.

        // ===== Section 4: Java's own interfaces: Comparable (if ahead) =====
        System.out.println("--- 4. Java's own interfaces: Comparable ---");
        // TODO 4d (if ahead, after TODO 4a to 4c): make an ArrayList<Vehicle> named fleet with
        //          car, truck, ev and scooter, in that order. Sort it with  Collections.sort(fleet);
        //          then print each vehicle's describe().
        ArrayList<Vehicle> fleet = new ArrayList<>();
        fleet.add(car);
        fleet.add(truck);
        fleet.add(ev);
        fleet.add(scooter);

        Collections.sort(fleet);
        for (Vehicle vehicle : fleet) {
            System.out.println(vehicle.describe());
        }
    }
}
