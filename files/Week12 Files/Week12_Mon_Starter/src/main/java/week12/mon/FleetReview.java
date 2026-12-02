package week12.mon;

import java.util.ArrayList;

// POINT: a child class gets the parent's fields and methods, builds the parent part first with super(...),
//        and can replace a parent method (override) or add a same-name version (overload).
// ASK:   "new ElectricCar(...) runs three constructors. Whose line prints first, and why?"
// HOW:   finish each TODO in Truck.java, then uncomment that section below and run this file.
//        Compare your console with the expected output in the LMS lesson.

public class FleetReview {
    public static void main(String[] args) {

        // ===== Section 1: extends and the "is a" test =====
        System.out.println("--- 1. extends ---");
        // After TODO 1, uncomment the next 4 lines.
         Truck t1 = new Truck("Renault", 2019, 14);             // PREDICT: Truck has no constructor yet. Does anything print here?
         System.out.println(t1.getBrand());  // getBrand() and getYear() come from Vehicle
         System.out.println(t1.getYear());
         System.out.println(t1.haul("gravel"));

        // SPOT THE BUG: uncomment the next line. Read the message.
         String todo1TruckBrand = t1.getBrand();

        // ===== Section 2: constructors and super(...) =====
        System.out.println("--- 2. Constructors and super(...) ---");
        ElectricCar ev = new ElectricCar("Tesla", 2024, 4, 500);   // * PREDICT: which trace lines print, in what order?
        System.out.println(ev);
        // After TODO 2, uncomment the next 2 lines.
         Truck t2 = new Truck("Volvo", 2020, 12);
         System.out.println(t2);
        // EXPLAIN WHAT CHANGED: after TODO 2, the trace lines in section 1 change. Why?

        // ===== Section 3: overriding and overloading =====
        Vehicle.showTrace = false;             // constructors are done: turn the trace lines off
        System.out.println("--- 3. Overriding and overloading ---");
        // After TODO 3, uncomment the next 5 lines.
         Truck t3 = new Truck("MAN", 2021, 18);
         System.out.println(t3);
         System.out.println(t3.maxSpeed());        // overriding: Truck's version replaces Vehicle's
         System.out.println(t3.maxSpeed(true));    // overloading: same name, different parameters
         System.out.println(t3.maxSpeed(false));

        // SPOT THE BUG: in Truck, rename maxSpeed() to maxSped() and compile. Then delete @Override and run.
        // EXTRA, SPOT THE BUG: in Truck's toString(), change  super.toString()  to  toString()  and run.

        // ===== Section 4: one list, many kinds of vehicle =====
        System.out.println("--- 4. One list, many kinds of vehicle ---");
        ArrayList<Vehicle> fleet = new ArrayList<>();
        fleet.add(new Vehicle("Generic", 2015));
        fleet.add(new Car("Toyota", 2022, 4));
        fleet.add(new ElectricCar("Tesla", 2024, 4, 500));

        // TODO 4a WRITE ONE LINE: add  new Truck("Volvo", 2020, 12)  to the fleet.
        fleet.add(new Truck("Volvo", 2020, 12));

        // TODO 4b: loop over the fleet and print each vehicle like this:  2022 Toyota, 4 doors -> 180 km/h
        //          PREDICT first: ElectricCar has no maxSpeed(). What number prints on the Tesla line?
        for (Vehicle v : fleet) {
            System.out.println(v + " -> " + v.maxSpeed() + " km/h");
        }

        // TODO 4c: find the slowest maxSpeed() in the fleet and print it like this:  Slowest: 90 km/h
        int slowestSpeed = 999;
        for (Vehicle v : fleet) {
            if (v.maxSpeed() < slowestSpeed) {
                slowestSpeed = v.maxSpeed();
            }
        }
        System.out.println("Slowest: " + slowestSpeed + " km/h");
    }
}
