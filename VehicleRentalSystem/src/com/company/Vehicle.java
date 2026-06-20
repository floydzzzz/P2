package com.company;

public abstract class Vehicle {
    private String plateNumber;
    private String brand;
    private String model;
    private double dailyPrice;
    private boolean available;

    public Vehicle(String plateNumber, String brand, String model, double dailyPrice, boolean available) {
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.model = model;
        this.dailyPrice = dailyPrice;
        this.available = available;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayInfo() {
        System.out.println("Plate Number: " + getPlateNumber());
        System.out.println("Brand: " + getBrand());
        System.out.println("Model: " + getModel());
        System.out.println("Daily Price: " + getDailyPrice());
        System.out.println("Available: " + isAvailable());
    }
    public double getExtraChargePercentage() {

        return 0.0;

    }


}
