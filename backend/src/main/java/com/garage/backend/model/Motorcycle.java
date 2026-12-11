package com.garage.backend.model;

public class Motorcycle extends Vehicle {

    private int engineCapacity;

    public Motorcycle(int id, String brand, String model, int year, int engineCapacity) {
        super(id, brand, model, year);

        validateEngineCapacity(engineCapacity);
        this.engineCapacity = engineCapacity;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        validateEngineCapacity(engineCapacity);
        this.engineCapacity = engineCapacity;
    }

    // DRY (DON'T REPEAT YOURSELF)
    private void validateEngineCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Kapasitas Mesin harus lebih dari 0!");
        }
    }

}
