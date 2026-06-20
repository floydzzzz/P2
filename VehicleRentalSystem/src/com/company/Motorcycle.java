package com.company;

public class Motorcycle extends Vehicle{

    private int engineCapacity;
    private boolean sidecar;

    public Motorcycle(String plateNumber, String brand, String model, double dailyPrice, boolean available, int engineCapacity, boolean sidecar) {
        super(plateNumber, brand, model, dailyPrice, available);
        this.engineCapacity = engineCapacity;
        this.sidecar = sidecar;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    public boolean isSidecar() {
        return sidecar;
    }

    public void setSidecar(boolean sidecar) {
        this.sidecar = sidecar;
    }
    @Override
    public double getExtraChargePercentage(){
        if(sidecar) {
            return 0.02;
        }
    return 0.0;
    }
    @Override
    public void displayInfo(){

        super.displayInfo();
        System.out.println("Engine Capacity: " + engineCapacity);
        System.out.println("Sidecar: " + sidecar);
    }
}
