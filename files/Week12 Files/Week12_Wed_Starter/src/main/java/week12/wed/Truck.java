package week12.wed;

// GIVEN: Monday's Truck (TODO 1 to 3 done), without the trace line and the no-argument constructor.
// Nothing to change here tonight, except for the SPOT THE BUG in section 1.

class Truck extends Vehicle {
    private int payloadTons;

    Truck(String brand, int year, int payloadTons) {
        super(brand, year);
        this.payloadTons = payloadTons;
    }

    int getPayloadTons() {
        return payloadTons;
    }

    String haul(String cargo) {
        return getBrand() + " truck hauls " + cargo;
    }

    @Override
    public String toString() {
        return super.toString() + ", " + payloadTons + " t payload";
    }

    // SPOT THE BUG (section 1, after TODO 1): comment out the next method, @Override included, and compile.
    @Override
    int maxSpeed() {
        return 90;
    }

    int maxSpeed(boolean loaded) {      // an OVERLOAD: does it count as maxSpeed()?
        if (loaded) {
            return 70;
        }
        return maxSpeed();
    }
}
