package org.example;

// AbstractionDemo.java

// Abstract class: partial implementation that can't be instantiated
abstract class Vehicle {
    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    // Abstract method: no body, every subclass must implement it
    public abstract double getFuelCost(double distanceKm);

    // Concrete method: shared behavior that all vehicles inherit
    public void showDetails(double distanceKm) {
        System.out.println(brand + " | Trip cost for " + distanceKm
                + " km: " + getFuelCost(distanceKm));
    }
}

// Interface: a pure contract for a capability
interface Electric {
    void charge();
}

class Car extends Vehicle {
    public Car(String brand) {
        super(brand);
    }

    @Override
    public double getFuelCost(double distanceKm) {
        return distanceKm * 8.5;   // petrol cost per km
    }
}

class ElectricCar extends Vehicle implements Electric {
    public ElectricCar(String brand) {
        super(brand);
    }

    @Override
    public double getFuelCost(double distanceKm) {
        return distanceKm * 2.0;   // electricity cost per km
    }

    @Override
    public void charge() {
        System.out.println(brand + " is charging...");
    }
}

public class AbstractionDemo {
    public static void main(String[] args) {
        // Vehicle v = new Vehicle("Generic");  // compile error: cannot instantiate abstract class

        Vehicle[] vehicles = { new Car("Toyota"), new ElectricCar("Tesla") };
        for (Vehicle v : vehicles) {
            v.showDetails(100);   // caller doesn't need to know how the cost is calculated
        }

        // Use the interface only when the object supports that capability
        Vehicle tesla = vehicles[1];
        if (tesla instanceof Electric) {
            ((Electric) tesla).charge();
        }
    }
}