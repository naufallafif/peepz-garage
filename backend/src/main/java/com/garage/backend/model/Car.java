package com.garage.backend.model;

public class Car extends Vehicle {
    private int numberOfDoors;

    public Car(int id, String brand, String model, int year, int numberOfDoors) {
        super(id, brand, model, year); // parent
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

}
