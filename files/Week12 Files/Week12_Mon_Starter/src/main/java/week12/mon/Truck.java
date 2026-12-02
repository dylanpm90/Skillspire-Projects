package week12.mon;

// YOURS: build Truck step by step, one TODO per part of today's class.
// Use Car.java as your model. After each TODO, uncomment that section in FleetReview.java and run it.

class Truck extends Vehicle {

    // TODO 1 (Part 1, extends):
    //   a) Make Truck a Vehicle.
    //   b) Add a private int field  payloadTons  and a getter  getPayloadTons().
    //   c) Add a method  String haul(String cargo)  that returns, for example,
    //      "Volvo truck hauls gravel"  (the brand, then " truck hauls ", then the cargo).
    //      Hint: brand is private in Vehicle. How can Truck read it?

    private int payloadTons;

    Truck(String brand, int year, int payloadTons) {
        super(brand, year);
        this.payloadTons = payloadTons;
        trace("  Truck (...) ran: " + payloadTons + " t");
    }

    public String haul(String cargo) {
        String cargoHaulStatement = "This " + getBrand() +
                " vehicle is hauling " + cargo + ".";
        return cargoHaulStatement;
    }

    public int getPayloadTons() {
        return payloadTons;
    }

    // TODO 2 (Part 2, constructors and super):
    //   a) Add the constructor  Truck(String brand, int year, int payloadTons).
    //      Hand brand and year up to Vehicle, set payloadTons, then add this trace line:
    //      trace("  Truck(...) ran: " + payloadTons + " t");
    //   b) Run FleetReview. Section 1 no longer compiles. Read the error, then fix it by adding
    //      a no-argument constructor that chains to the one you just wrote:  this("Unknown", 0, 0);
    // TODO 3 (Part 3, overriding and overloading):
    //   a) Override toString() so a truck prints like  "2020 Volvo, 12 t payload".  Reuse Vehicle's text
    //      with super.toString(), and use the payloadTons field (not the number 12).
    //   b) Override maxSpeed() to return 90. Put @Override on it.
    //   c) Overload maxSpeed with a version that takes  boolean loaded :
    //      a loaded truck returns 70; otherwise return the normal maxSpeed().

    @Override
    int maxSpeed() {
        return 90;
    }

    int maxSpeed(boolean loaded) {
        if (loaded) {
            return 70;
        }
        return maxSpeed();
    }

    @Override
    public String toString() {
        return super.toString() + ", " + getPayloadTons() + " t payload";
    }
}
