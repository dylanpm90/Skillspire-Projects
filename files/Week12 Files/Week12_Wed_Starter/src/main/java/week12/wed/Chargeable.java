package week12.wed;

// YOURS for TODO 2a. An interface says what a class CAN DO, not what it IS.

// TODO 2a: write  interface Chargeable  with these two methods, without bodies:
//              int getBatteryPercent();
//              void charge(int percent);
//          You don't need to write public or abstract: in an interface,
//          a method without a body is both automatically.

interface Chargable {
    int getBatteryPercent();

    void charge(int percent);
}