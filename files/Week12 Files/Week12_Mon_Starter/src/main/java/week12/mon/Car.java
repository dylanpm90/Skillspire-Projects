package week12.mon;

// GIVEN, the worked example: a Car IS A Vehicle. Use it as your model for Truck.
// Look for: extends, super(...) as the first line, @Override, super.toString().

class Car extends Vehicle {
    private int doors;

    Car(String brand, int year, int doors) {
        super(brand, year);             // first line: hand brand and year up to Vehicle
        this.doors = doors;             // then set Car's own field
        trace("  Car(...) ran: " + doors + " doors");
    }

    int getDoors() {
        return doors;
    }

    @Override
    int maxSpeed() {                    // OVERRIDING: same name, same parameters, replaces Vehicle's
        return 180;
    }

    @Override
    public String toString() {
        return super.toString() + ", " + doors + " doors";   // Vehicle's text, plus Car's part
    }
}
