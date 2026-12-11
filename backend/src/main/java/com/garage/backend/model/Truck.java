package com.garage.backend.model;

public class Truck extends Vehicle {
    private int loadCapacity;

    public Truck(int id, String brand, String model, int year, int loadCapacity) {
        super(id, brand, model, year);
        if (loadCapacity <= 0) {
            throw new IllegalArgumentException("Beban harus lebih dari 0kg !");
        }
        this.loadCapacity = loadCapacity;

    }

    public int getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(int loadCapacity) {
        if (loadCapacity <= 0) {
            throw new IllegalArgumentException("Beban harus lebih dari 0kg !");
        }
        this.loadCapacity = loadCapacity;
    }

}
