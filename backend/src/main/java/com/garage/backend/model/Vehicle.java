package com.garage.backend.model;

import java.time.Year;

public abstract class Vehicle {
    private int id;
    private String brand;
    private String model;
    private int year;

    public Vehicle(int id, String brand, String model, int year) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID harus lebih besar dari 0");
        }
        this.id = id;

        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand tidak boleh kosong");
        }

        this.brand = brand.trim();

        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model tidak boleh kosong");
        }
        this.model = model.trim();

        if (year <= 0 || year > Year.now().getValue()) {
            throw new IllegalArgumentException("Masukkan Tahun yang valid");
        }
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public void setBrand(String brand) {

        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand tidak boleh kosong");
        }
        this.brand = brand.trim();
    }

    public void setModel(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model tidak boleh kosong");
        }
        this.model = model.trim();
    }

    public void setYear(int year) {

        if (year <= 0 || year > Year.now().getValue()) {
            throw new IllegalArgumentException("Masukkan Tahun yang valid");
        }
        this.year = year;
    }

}
