package com.company;

public class RentalManager {

    private RentalContract[] contracts;
    private int count;

    public RentalManager(){
        contracts = new RentalContract[100];
        count = 0;

    }
    public void addContract(RentalContract contract){
        contracts[count] = contract;
        count++;
    }
    public void displayContracts(){
        for (int i = 0; i < count; i++) {
            System.out.println("Contract ID: " + contracts[i].getContractId());
            System.out.println("------------------");
        }
    }
    public RentalContract searchContract(int contractId){
        for (int i = 0; i < count; i++) {
            if (contracts[i].getContractId() == contractId){
                return contracts[i];
            }
        }
        return null;
    }
    public void returnVehicle(int contractId, int lateDays){

        RentalContract contract = searchContract(contractId);
        if (contract != null) {

            contract.setLateDays(lateDays);
            contract.setActive(false);
            contract.getVehicle().setAvailable(true);
        }
    }
    public double calculatePenalty(RentalContract contract){

        return contract.getBasicCost() * 0.10 * contract.getLateDays();
    }
    public double calculateBasicCost(RentalContract contract) {
    double base = contract.getVehicle().getDailyPrice() * contract.getRentalDays();
    double extraCharge = base * contract.getVehicle().getExtraChargePercentage();
    double totalBeforeDiscount = base + extraCharge;
    double discount = totalBeforeDiscount * contract.getCustomer().getDiscountRate();
    
    return totalBeforeDiscount - discount;
}
    public void setContractsBasicCost(RentalContract contract) {

        contract.setBasicCost(calculateBasicCost(contract));
    }
    public void displayInvoice(RentalContract contract) {

        System.out.println("Contract ID: " + contract.getContractId());

        System.out.println("Basic Cost: " + contract.getBasicCost());

        System.out.println("Penalty: " + calculatePenalty(contract));
    }
    public void displayActiveContracts() {

        for (int i = 0; i < count; i++) {
            if (contracts[i].isActive()){
                System.out.println(contracts[i].getContractId());
            }
        }
    }
    public void displayFinishedContracts(){

        for (int i = 0; i < count; i++) {

            if (!contracts[i].isActive()) {

                System.out.println(contracts[i].getContractId());
            }
        }
    }
    public void displayCurrentCustomers(){
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (contracts[i].isActive()){
                System.out.println("Contract ID: " + contracts[i].getContractId());
                System.out.println("Rented Vehicle Plate: " + contracts[i].getVehicle().getPlateNumber());
                contracts[i].getCustomer().displayInfo();
                System.out.println("--------------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No active contracts or VIP customers found.");
        }
    }
    public double calculateTotalRevenue(){

        double total = 0;

        for (int i = 0; i < count; i++) {

            total += contracts[i].getBasicCost();
        }
        return total;
    }

}
