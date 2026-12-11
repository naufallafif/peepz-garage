package com.garage.backend.model;

public class Car extends Vehicle {
    private int numberOfDoors;

    public Car(int id, String brand, String model, int year, int numberOfDoors) {
        super(id, brand, model, year); // parent

        // if (numberOfDoors < 2) {
        // throw new IllegalArgumentException("Tidak ada Mobil dibawah 2 pintu");
        // } else if (numberOfDoors > 6) {
        // throw new IllegalArgumentException("Tidak ada Mobil diatas 6 pintu");
        // }

        validateNumberOfDoors(numberOfDoors);
        this.numberOfDoors = numberOfDoors;

    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        // if (numberOfDoors < 2) {
        // throw new IllegalArgumentException("Tidak ada Mobil dibawah 2 pintu");
        // } else if (numberOfDoors > 6) {
        // throw new IllegalArgumentException("Tidak ada Mobil diatas 6 pintu");
        // }
        validateNumberOfDoors(numberOfDoors);
        this.numberOfDoors = numberOfDoors;
    }

    private void validateNumberOfDoors(int number) {
        if (number < 2) {
            throw new IllegalArgumentException("Tidak ada Mobil dibawah 2 pintu");
        } else if (number > 6) {
            throw new IllegalArgumentException("Tidak ada Mobil diatas 6 pintu");
        }
    }

}
