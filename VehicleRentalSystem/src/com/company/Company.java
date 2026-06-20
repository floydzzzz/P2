package com.company;

public class Company extends Customer{

    private String commercialRegister;
    private double discountRate;

    public Company(int customerId, String customerName, String address, String phoneNumber, String commercialRegister, double discountRate) {
        super(customerId, customerName, address, phoneNumber);
        this.commercialRegister = commercialRegister;
        this.discountRate = discountRate;
    }

    public String getCommercialRegister() {
        return commercialRegister;
    }

    public void setCommercialRegister(String commercialRegister) {
        this.commercialRegister = commercialRegister;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(double discountRate) {
        this.discountRate = discountRate;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();

        System.out.println("Commercial Register: " + commercialRegister);
        System.out.println("Discount Rate: " + discountRate);


    }
}
