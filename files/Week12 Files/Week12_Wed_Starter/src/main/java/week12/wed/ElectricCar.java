package week12.wed;

// GIVEN: Monday's ElectricCar, without the trace line. You add to it in TODO 2b.

// TODO 2b: on the class line below, add  implements Chargeable  after  extends Car.
class ElectricCar extends Car implements Chargable {
    private int rangeKm;

    // TODO 2b: declare  private int batteryPercent;  Java initializes it to zero,
    //          so a new car arrives with an empty battery. Update it inside charge(int percent).
    private int batteryPercent;

    ElectricCar(String brand, int year, int doors, int rangeKm) {
        super(brand, year, doors);
        this.rangeKm = rangeKm;
    }

    int getRangeKm() {
        return rangeKm;
    }

    // TODO 2b: write Chargeable's two methods here. Each one needs @Override and  public.
    //          getBatteryPercent() returns the field.
    //          charge(int percent) adds percent to the field, but the battery never goes above 100.
    public int getBatteryPercent() {
        return batteryPercent;
    }

    public void charge(int percent){
        batteryPercent += percent;
        if (batteryPercent > 100) {
            batteryPercent = 100;
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", " + rangeKm + " km range";
    }
}
