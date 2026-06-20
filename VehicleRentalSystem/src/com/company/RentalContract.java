package com.company;

public class RentalContract {

    private int contractId;
    private Vehicle vehicle;
    private Customer customer;
    private String rentalDate;
    private int rentalDays;
    private double basicCost;
    private String returnDate;
    private int lateDays;
    private boolean active;

    public RentalContract(int contractId, Vehicle vehicle, Customer customer, String rentalDate, int rentalDays, double basicCost, String returnDate, int lateDays) {
        this.contractId = contractId;
        this.vehicle = vehicle;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.rentalDays = rentalDays;
        this.basicCost = basicCost;
        this.returnDate = returnDate;
        this.lateDays = lateDays;
        this.active = true;
    }

    public int getContractId() {
        return contractId;
    }

    public void setContractId(int contractId) {
        this.contractId = contractId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(String rentalDate) {
        this.rentalDate = rentalDate;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }

    public double getBasicCost() {
        return basicCost;
    }

    public void setBasicCost(double basicCost) {
        this.basicCost = basicCost;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public int getLateDays() {
        return lateDays;
    }

    public void setLateDays(int lateDays) {
        this.lateDays = lateDays;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
