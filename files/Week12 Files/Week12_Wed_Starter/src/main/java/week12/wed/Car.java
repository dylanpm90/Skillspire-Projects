package week12.wed;

// GIVEN: Monday's Car, without the trace line. Nothing to change here tonight.

class Car extends Vehicle {
    private int doors;

    Car(String brand, int year, int doors) {
        super(brand, year);             // first line: hand brand and year up to Vehicle
        this.doors = doors;
    }

    int getDoors() {
        return doors;
    }

    @Override
    int maxSpeed() {
        return 180;
    }

    @Override
    public String toString() {
        return super.toString() + ", " + doors + " doors";
    }
}
