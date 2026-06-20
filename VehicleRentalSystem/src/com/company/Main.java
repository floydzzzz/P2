 package com.company;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        VehicleManager vehicleManager = new VehicleManager();
        CustomerManager customerManager = new CustomerManager();
        RentalManager rentalManager = new RentalManager();

        Vehicle car1 = new Car("A-1234", "Toyota", "Camry", 50.0, true, "Gasoline", 5, true);
        Vehicle car2 = new Car("B-1234", "Kia", "Optima", 100.0, true, "Gasoline", 4, true);

        Vehicle bike1 = new Motorcycle("M-9988", "Yamaha", "R1", 25.0, true, 1000, false);

        Vehicle truck1 = new Truck("T-7722", "Volvo", "FH16", 150.0, true, 25.5, true);

        Customer person1 = new individual(101, "Ahmad", "Al-baramkeh", "095578653", "DL-998877", "1995-05-15");
        Customer person2 = new individual(102, "Sarah", "Jaramana", "098145364", "DL-554433", "2000-11-22");

        Customer comp1 = new Company(201, "Google", "California", "0112223344", "CR-10109988", 0.15);

        vehicleManager.addVehicle(car1);
        vehicleManager.addVehicle(car2);
        vehicleManager.addVehicle(bike1);
        vehicleManager.addVehicle(truck1);

        customerManager.addCustomer(person1);
        customerManager.addCustomer(person2);
        customerManager.addCustomer(comp1);


        int choice ;
        do{
            System.out.println("1. Add Vehicle");
            System.out.println("2. Add Customer");
            System.out.println("3. Create Rental Contract");
            System.out.println("4. Display & Manage Vehicles");
            System.out.println("5. Display & Manage Customers");
            System.out.println("6. Display Active Contracts & Invoices");
            System.out.println("7. Return Vehicle & Advanced Reports");
            System.out.println("0. Exit");
            System.out.println("Enter your choice: ");
            choice = input.nextInt();

            switch(choice) {

                case 1:
                    System.out.println("1. Car");
                    System.out.println("2. Motorcycle");
                    System.out.println("3. Truck");

                    int vehicleType = input.nextInt();

                    System.out.println("Plate Number: ");
                    String platNumber = input.next();

                    System.out.println("Brand: ");
                    String brand = input.next();

                    System.out.println("Model: ");
                    String model = input.next();

                    System.out.println("Daily Price: ");
                    double dailyPrice = input.nextDouble();

                    if (vehicleType == 1){
                        System.out.println("Fuel Type (Gasoline/Diesel/Electric): ");
                        String fuelType = input.next();

                        System.out.println("Seats: ");
                        int seats = input.nextInt();

                        System.out.println("Air Conditioned (true/false): ");
                        boolean airConditioned = input.nextBoolean();

                        Car car = new Car(platNumber,brand,model,dailyPrice,true,fuelType,seats,airConditioned);
                        vehicleManager.addVehicle(car);
                        System.out.println("mabrok your car is added successfully!");
                    }
                    else if(vehicleType == 2){
                        System.out.println("Engine Capacity: ");
                        int engineCapacity = input.nextInt();

                        System.out.println("Sidecar (true/false): ");
                        boolean sidecar = input.nextBoolean();

                        Motorcycle motorcycle = new Motorcycle(platNumber ,brand ,model ,dailyPrice ,true ,engineCapacity ,sidecar);
                        vehicleManager.addVehicle(motorcycle);
                        System.out.println("mabrok your MotorCycle is added successfully!");
                    }
                    else if (vehicleType == 3){
                        System.out.println("Load Capacity: ");
                        double loadCapacity = input.nextDouble();

                        System.out.println("Refrigerated (true/false): ");
                        boolean refrigerated = input.nextBoolean();

                        Truck truck = new Truck(platNumber,brand,model,dailyPrice,true,loadCapacity,refrigerated);
                        vehicleManager.addVehicle(truck);
                        System.out.println("mabrok your Truck is added successfully!");
                    }
                    break;

                case 2:
                    System.out.println("1. Individual");
                    System.out.println("2. Company");

                    int customerType = input.nextInt();

                    System.out.println("Customer ID: ");
                    int customerId = input.nextInt();

                    System.out.println("Customer Name: ");
                    String customerName = input.next();

                    System.out.println("Address: ");
                    String address = input.next();

                    System.out.println("Phone Number: ");
                    String phoneNumber = input.next();
                    if (customerType == 1){
                    System.out.println("Driving License Number: ");
                    String drivinglicenseNumber = input.next();

                    System.out.println("Birth Date: ");
                    String birthDate = input.next();

                    individual individualCustomer = new individual(customerId,customerName,address,phoneNumber,drivinglicenseNumber,birthDate);
                    customerManager.addCustomer(individualCustomer);
                        System.out.println("Mabrok Customer added successfully! ");
                }
                else if (customerType == 2){
                    System.out.println("Commercial Register: ");
                    String commercialRegister = input.next();

                    System.out.println("Discount Rate (Enter integer like 20 for 20%): ");
                    double inputDiscount = input.nextDouble();
                    double discountRate = inputDiscount / 100.0;

                    Company companyCustomer = new Company(customerId, customerName, address, phoneNumber, commercialRegister, discountRate);
                    customerManager.addCustomer(companyCustomer);
                        System.out.println("Mabrok Customer added successfully! ");
                }
                    break;

                case 3:
                    System.out.println("Contract ID: ");
                    int contractId = input.nextInt();

                    System.out.println("Enter Vehicle Plate Number: ");
                    String searchPlate = input.next();
                    Vehicle vehicle = vehicleManager.searchVehicle(searchPlate);

                    System.out.println("Enter Customer ID: ");
                    int searchCustId = input.nextInt();
                    Customer customer = customerManager.searchCustomer(searchCustId);

                    if (vehicle == null) {
                        System.out.println("Vehicle not found!");
                        break;
                    }
                    if (!vehicle.isAvailable()) {
                        System.out.println("Vehicle is already rented!");
                        break;
                    }
                    if (customer == null) {
                        System.out.println("Customer not found!");
                        break;
                    }

                    System.out.println("Rental Date: ");
                    String rentalDate = input.next();

                    System.out.println("Rental Days: ");
                    int rentalDays = input.nextInt();

                    RentalContract contract = new RentalContract(contractId, vehicle, customer, rentalDate, rentalDays, 0.0, "N/A", 0);

                    rentalManager.setContractsBasicCost(contract);

                    rentalManager.addContract(contract);
                    vehicle.setAvailable(false);
                    System.out.println("Contract created successfully! Calculated Cost: " + contract.getBasicCost());
                    break;

                case 4:
                    System.out.println("1. Display All Vehicles");
                    System.out.println("2. Display Available Vehicles Only");
                    System.out.println("3. Delete Vehicle");
                    int sub4 = input.nextInt();
                    if (sub4 == 1) {
                        vehicleManager.displayVehicles();
                    } else if (sub4 == 2) {
                        vehicleManager.displayAvailableVehicle();
                    } else if (sub4 == 3) {
                        System.out.println("Enter Vehicle Plate Number to Delete: ");
                        String delPlate = input.next();
                        boolean isRemoved = vehicleManager.removeVehicle(delPlate);
                        if (isRemoved) {
                            System.out.println("Vehicle removed successfully!");
                        } else{
                        System.out.println("Cannot remove vehicle! It is either currently rented (has an active contract) or not found.");
                    }
                    }
                    break;
                 case 5:
                System.out.println("1. Display All Customers");
                System.out.println("2. Edit Customer Phone Number");
                int sub5 = input.nextInt();
                if (sub5 == 1) {
                    customerManager.displayCustomers();
                } else if (sub5 == 2) {
                    System.out.println("Enter Customer ID to Edit: ");
                    int editId = input.nextInt();
                    System.out.println("Enter New Phone Number: ");
                    String newPhone = input.next();
                    customerManager.updateCustomer(editId, newPhone);
                    System.out.println("Operation completed.");
                }
                break;

                case 6:
                    System.out.println("1. Display Active Contracts IDs");
                    System.out.println("2. Display Customers with Active Contracts");
                    System.out.println("3. Display Specific Contract Invoice");
                    int sub6 = input.nextInt();

                    if (sub6 == 1) {
                        rentalManager.displayActiveContracts();
                    } else if (sub6 == 2) {
                        rentalManager.displayCurrentCustomers();
                    } else if (sub6 == 3) {
                        System.out.println("Enter Contract ID: ");
                        int invId = input.nextInt();
                        RentalContract found = rentalManager.searchContract(invId);
                        if (found != null) {
                            rentalManager.displayInvoice(found);
                        } else {
                            System.out.println("Contract not found!");
                        }
                    }
                    break;

                case 7:
                    System.out.println("1. Return Vehicle (End Contract)");
                    System.out.println("2. Display Total Revenue");
                    System.out.println("3. Display Finished Contracts IDs");
                    System.out.println("4. Display Most Rented Vehicles Report");
                    System.out.println("5. Display VIP Customers Report");
                    int sub7 = input.nextInt();

                    if (sub7 == 1) {
                        System.out.println("Enter Contract ID: ");
                        int retId = input.nextInt();
                        System.out.println("Enter Late Days (0 if none): ");
                        int lateDays = input.nextInt();

                        RentalContract retContract = rentalManager.searchContract(retId);
                        if (retContract != null) {
                            rentalManager.returnVehicle(retId, lateDays);
                            System.out.println("Vehicle returned successfully!");
                            System.out.println("--- Invoice Details ---");
                            rentalManager.displayInvoice(retContract);
                        } else {
                            System.out.println("Contract not found!");
                        }
                    } else if (sub7 == 2) {
                        System.out.println("Total Revenue: " + rentalManager.calculateTotalRevenue());
                    } else if (sub7 == 3) {
                        rentalManager.displayFinishedContracts();
                    } else if (sub7 == 4) {
                        System.out.println("--- Most Rented Vehicles Report ---");
                        vehicleManager.displayVehicles();
                    } else if (sub7 == 5) {
                        System.out.println("--- VIP Customers Report ---");
                        rentalManager.displayCurrentCustomers();
                    }
                    break;

                case 0:
                    System.out.println("Goodbye see you later !");
                    break;
                default:
                System.out.println("Invalid choice");
            }
        } while (choice != 0);

    }
}