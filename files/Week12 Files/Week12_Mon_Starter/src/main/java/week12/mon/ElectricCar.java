package week12.mon;

// GIVEN: multilevel inheritance. Vehicle -> Car -> ElectricCar.
// Creating one ElectricCar runs three constructors. Whose runs first?

class ElectricCar extends Car {
    private int rangeKm;

    ElectricCar(String brand, int year, int doors, int rangeKm) {
        super(brand, year, doors);      // hands three values up to Car
        this.rangeKm = rangeKm;
        trace("  ElectricCar(...) ran: " + rangeKm + " km");
    }

    int getRangeKm() {
        return rangeKm;
    }

    @Override
    public String toString() {
        return super.toString() + ", " + rangeKm + " km range";
    }

    // No maxSpeed() here on purpose. Section 4 asks whose maxSpeed() runs for an ElectricCar.
}
