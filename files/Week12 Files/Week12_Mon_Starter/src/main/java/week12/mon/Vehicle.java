package week12.mon;

// GIVEN: the parent class for the whole fleet. Read it; don't change it.
// Every Car, ElectricCar and Truck IS A Vehicle, so they all get what is in here.

class Vehicle {
    // Week 4: a static field belongs to the class, not to one object,
    // so one switch turns the constructor trace lines on or off for every vehicle.
    static boolean showTrace = true;

    private String brand;           // private: a child class can't touch these directly
    private int year;

    // No-argument constructor. Section 1 uses it until you write Truck's own constructors.
    Vehicle() {
        this.brand = "Unknown";
        this.year = 0;
        trace("  Vehicle() ran");
    }

    Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        trace("  Vehicle(brand, year) ran: " + brand);
    }

    String getBrand() {
        return brand;
    }

    int getYear() {
        return year;
    }

    int maxSpeed() {                // km/h; child classes can override this
        return 120;
    }

    @Override
    public String toString() {
        return year + " " + brand;
    }

    static void trace(String message) {
        if (showTrace) {
            System.out.println(message);
        }
    }
}
