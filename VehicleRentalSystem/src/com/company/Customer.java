package com.company;

public abstract class Customer {
    private int customerId;
    private String customerName;
    private String address;
    private String phoneNumber;

    public Customer(int customerId, String customerName, String address, String phoneNumber) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public void displayInfo(){
        System.out.println("Customer ID : " + customerId);
        System.out.println("Customer Name : " +customerName);
        System.out.println("Address : " +address);
        System.out.println("Phone Number : " +phoneNumber);
    }
    public double getDiscountRate(){
        return 0.0;
    }
}
