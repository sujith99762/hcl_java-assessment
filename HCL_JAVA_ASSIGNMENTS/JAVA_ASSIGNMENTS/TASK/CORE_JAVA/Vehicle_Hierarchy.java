
/*
Question: Inheritance, Abstract Class and Interfaces

Scenario:
A vehicle rental company has cars and bikes. Some vehicles
are electric and can be charged.

Requirements:
1. Create an abstract class Vehicle with an abstract method
   rentPerDay() and a normal method showDetails().
2. Create Car and Bike classes that extend Vehicle
   (method overriding).
3. Create an interface Chargeable with an abstract method,
   a default method and a static method.
4. ElectricCar extends Car and implements Chargeable
   (multilevel inheritance + interface).
5. Calculate the bill using method overloading
   (days only / days + discount).
6. Use runtime polymorphism with a Vehicle array.

Concepts:
extends, implements, abstract, interface, default method,
static method, overriding, overloading, polymorphism.
*/

class Vehicle_Hierarchy {

    // 1. Abstract class
    static abstract class Vehicle {
        protected String number;
        protected String brand;

        Vehicle(String number, String brand) {
            this.number = number;
            this.brand = brand;
        }

        abstract double rentPerDay();

        void showDetails() {
            System.out.println(getClass().getSimpleName() + " : " + brand
                    + " (" + number + ") - Rs." + rentPerDay() + "/day");
        }
    }

    // 2. Car and Bike
    static class Car extends Vehicle {
        Car(String number, String brand) {
            super(number, brand);
        }

        @Override
        double rentPerDay() {
            return 2500;
        }
    }

    static class Bike extends Vehicle {
        Bike(String number, String brand) {
            super(number, brand);
        }

        @Override
        double rentPerDay() {
            return 600;
        }
    }

    // 3. Interface
    interface Chargeable {
        int chargeTimeInHours();

        default void startCharging() {
            System.out.println("    Charging started... needs "
                    + chargeTimeInHours() + " hours");
        }

        static String chargerType() {
            return "Type-2 AC Charger";
        }
    }

    // 4. Multilevel inheritance + interface
    static class ElectricCar extends Car implements Chargeable {
        ElectricCar(String number, String brand) {
            super(number, brand);
        }

        @Override
        double rentPerDay() {
            return super.rentPerDay() + 1000;
        }

        @Override
        public int chargeTimeInHours() {
            return 6;
        }
    }

    // 5. Method overloading
    static double calculateBill(Vehicle v, int days) {
        return v.rentPerDay() * days;
    }

    static double calculateBill(Vehicle v, int days, double discountPercent) {
        double amount = calculateBill(v, days);
        return amount - (amount * discountPercent / 100);
    }

    public static void main(String[] args) {

        // 6. Runtime polymorphism - parent reference, child objects
        Vehicle[] fleet = {
            new Car("AP07 AB 1234", "Maruti Swift"),
            new Bike("AP16 CD 5678", "Royal Enfield"),
            new ElectricCar("TS09 EV 4321", "Tata Nexon EV")
        };

        System.out.println("Available Vehicles:");
        for (Vehicle v : fleet) {
            v.showDetails();
            if (v instanceof Chargeable) {
                ((Chargeable) v).startCharging();
            }
        }

        System.out.println("\nCharger used: " + Chargeable.chargerType());

        System.out.println("\nBill for Car, 3 days            : Rs." + calculateBill(fleet[0], 3));
        System.out.println("Bill for Electric Car, 3 days, 10% off: Rs." + calculateBill(fleet[2], 3, 10));
    }
}
