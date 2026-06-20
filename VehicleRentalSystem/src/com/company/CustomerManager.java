package com.company;

public class CustomerManager {

    private Customer[] customers;
    private int count;

    public CustomerManager(){
        customers = new Customer[100];
        count = 0;
    }
    public void addCustomer(Customer customer){

        customers[count] = customer;
        count++;
    }
    public void displayCustomers(){

        for (int i = 0; i < count; i++) {
            customers[i].displayInfo();
            System.out.println("----------------");
        }

    }

    public Customer searchCustomer(int customerId){
        for (int i = 0; i < count; i++) {

            if (customers[i].getCustomerId() == customerId){

                return customers[i];
            }
        }
        return null;
    }
    public void updateCustomer(int customerId, String newPhone) {

        Customer customer = searchCustomer(customerId);
        if (customer != null) {
            customer.setPhoneNumber(newPhone);

        }
    }

}
