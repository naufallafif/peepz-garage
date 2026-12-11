package com.garage.backend.model;

public class Truck extends Vehicle {
    private int loadCapacity;

    public Truck(int id, String brand, String model, int year, int loadCapacity) {
        super(id, brand, model, year);

        this.loadCapacity = loadCapacity;

    }

    public int getLoadCapacity() {
        return loadCapacity;
    }
}
