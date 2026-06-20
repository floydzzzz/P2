package com.company;

public class Car extends Vehicle{
    private String fuelType;
    private int seats;
    private boolean airConditioned;

    public Car(String plateNumber, String brand, String model, double dailyPrice, boolean available, String fuelType, int seats, boolean airConditioned) {
        super(plateNumber, brand, model, dailyPrice, available);
        this.fuelType = fuelType;
        this.seats = seats;
        this.airConditioned = airConditioned;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    public void setAirConditioned(boolean airConditioned) {
        this.airConditioned = airConditioned;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Seats: " + seats);
        System.out.println("Air Conditioned: " + airConditioned);
    }
    @Override
    public double getExtraChargePercentage(){

        if(fuelType != null && fuelType.equals("Electric Car")){

            return 0.05;
        }
        return 0.0;
    }
}
