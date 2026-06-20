package com.company;

public class Truck extends Vehicle{
    private double loadCapacity;
    private boolean refrigerated;

    public Truck(String plateNumber, String brand, String model, double dailyPrice, boolean available, double loadCapacity, boolean refrigerated) {
        super(plateNumber, brand, model, dailyPrice, available);
        this.loadCapacity = loadCapacity;
        this.refrigerated = refrigerated;
    }

    public double isLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(double loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    public boolean isRefrigerated() {
        return refrigerated;
    }

    public void setRefrigerated(boolean refrigerated) {
        this.refrigerated = refrigerated;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Load Capacity: " + loadCapacity);
        System.out.println("Refrigerated: " + refrigerated);
    }
    @Override
    public double getExtraChargePercentage(){

        if(refrigerated){
            return 0.05;
        }
        return 0.0;
    }
}
