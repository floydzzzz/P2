package com.company;

public class VehicleManager {

    private Vehicle[] vehicles;
    private int count;

    public VehicleManager(){
        vehicles = new Vehicle[100];
        count = 0;
    }
    public void addVehicle(Vehicle vehicle){
        vehicles[count] = vehicle;
        count++;
    }
    public void displayVehicles(){
        for (int i = 0; i < count; i++) {
            vehicles[i].displayInfo();
            System.out.println("-------------");
        }
    }

    public Vehicle searchVehicle(String plateNumber){

        for (int i = 0; i < count; i++) {
            if (vehicles[i].getPlateNumber().equals(plateNumber)){
                return vehicles[i];
            }
        }
        return null;
    }

    public boolean removeVehicle(String plateNumber){

        for (int i = 0; i < count; i++) {
            if (vehicles[i].getPlateNumber().equals(plateNumber)){
               if (!vehicles[i].isAvailable()){
                   return false;
               }
                for (int j = i; j < count - 1; j++) {
                    vehicles[j] = vehicles[j + 1];
                }
                vehicles[count -1] = null;
                count--;
                return true;
            }
        }
        return false;
    }
    public void displayAvailableVehicle(){
    boolean found = false;
        for (int i = 0; i < count; i++) {
            if (vehicles[i].isAvailable()){
                vehicles[i].displayInfo();
                System.out.println("-----------------");
                found = true;
            }
        }
        if (!found){
            System.out.println("No available vehicles found! soooorry");
        }
    }
}
