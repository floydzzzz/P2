package com.company;

public class individual extends Customer{
    private String drivinglicenseNumber;
    private String birthDate;

    public individual(int customerId, String customerName, String address, String phoneNumber, String drivinglicenseNumber, String birthDate) {
        super(customerId, customerName, address, phoneNumber);
        this.drivinglicenseNumber = drivinglicenseNumber;
        this.birthDate = birthDate;
    }

    public String getDrivinglicenseNumber() {
        return drivinglicenseNumber;
    }

    public void setDrivinglicenseNumber(String drivinglicenseNumber) {
        this.drivinglicenseNumber = drivinglicenseNumber;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }
    @Override
    public void displayInfo(){
        super.displayInfo();

        System.out.println("Driving license Number: " + drivinglicenseNumber);
        System.out.println("Birth Date: " + birthDate);

    }
}
