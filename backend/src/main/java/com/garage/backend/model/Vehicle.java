package com.garage.backend.model;

public abstract class Vehicle {
    private int id;
    private String brand;
    private String model;
    private int year;

    public Vehicle(int id, String brand, String model, int year) {
        if (id <=0 ) {
            throw new IllegalArgumentException("ID tidak boleh kurang dari 0");
        }
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

}
