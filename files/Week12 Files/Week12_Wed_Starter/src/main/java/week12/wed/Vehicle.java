package week12.wed;

// YOURS for TODO 1 (and TODO 4 if ahead). Right now this is Monday's Vehicle,
// without the trace lines and without the no-argument constructor.

import java.util.Comparator;

// TODO 1a: make Vehicle abstract (one word on the class line below).
// TODO 4a (if ahead): add  implements Comparable<Vehicle>  to the class line below.
abstract class Vehicle implements Comparable<Vehicle> {
    private String brand;
    private int year;

    // This constructor stays after TODO 1. Each child's super(brand, year) still calls it.
    Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    String getBrand() {
        return brand;
    }

    int getYear() {
        return year;
    }

    // TODO 1b: every vehicle has a top speed, but "120 for a plain vehicle" means nothing.
    //          Turn maxSpeed() into an abstract method: no body, ending with a semicolon.
    abstract int maxSpeed();

    // TODO 1c: add a normal (concrete) method  String describe()  that returns
    //          toString() + " -> " + maxSpeed() + " km/h"
    //          for example  "2020 Volvo, 12 t payload -> 90 km/h".  Whose maxSpeed() runs for a Truck?
    String describe() {
        return toString() + " -> " + maxSpeed() + " km/h";
    }

    // TODO 4b (if ahead): add  public int compareTo(Vehicle other)  with @Override.
    //          Return  Integer.compare(maxSpeed(), other.maxSpeed())  so slower vehicles come first.
    public int compareTo(Vehicle other) {
        return Integer.compare(this.maxSpeed(), other.maxSpeed());
    }

    @Override
    public String toString() {
        return year + " " + brand;
    }
}
