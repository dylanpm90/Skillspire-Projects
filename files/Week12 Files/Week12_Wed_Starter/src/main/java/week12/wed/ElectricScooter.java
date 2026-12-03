package week12.wed;

// YOURS for TODO 2c. A scooter IS A Vehicle and CAN charge, but it is not a Car.

// TODO 2c: write  class ElectricScooter  that extends Vehicle and implements Chargeable, with:
//   - a constructor  ElectricScooter(String brand, int year)  that calls super(...)
//   - maxSpeed() returning 25, with @Override (Vehicle's maxSpeed() is abstract after TODO 1)
//   - toString() returning Vehicle's text plus " scooter", for example  "2023 Segway scooter"
//   - a private int field  batteryPercent,  and Chargeable's two methods, written the same way as in ElectricCar

class ElectricScooter extends Vehicle implements Chargable {

    private int batteryPercent;

    ElectricScooter(String brand, int year) {
        super(brand, year);
    }

    public int getBatteryPercent() {
        return batteryPercent;
    }

    public void charge(int percent) {
        batteryPercent += percent;
        if (batteryPercent > 100) {
            batteryPercent = 100;
        }
    }

    @Override
    int maxSpeed() {
        return 25;
    }

    @Override
    public String toString() {
        return super.toString() + " scooter";
    }
}