package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    public static final String PINK = "\u001B[35m";
    public static final String RESET = "\u001B[0m";
    public static final String BLUE = "\u001B[35m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String CYAN = "\u001B[36m";
    public static final String YELLOW = "\u001B[33m";
    Dealership dealership;

    public void display() {
        init();
        Scanner scanner = new Scanner(System.in);

        int choice = 0;

        while (choice != 99) {
            System.out.println(PINK +
                    "\n╔══════════════════════════════════════╗");
            System.out.println("         IQRA'S DEALERSHIP");
            System.out.println("              SYSTEM");
            System.out.println("╚══════════════════════════════════════╝"
                    + RESET);

            System.out.println(CYAN + "1 - View All Vehicles" + RESET);
            System.out.println(CYAN + "2 - Find Vehicles By Color" + RESET);
            System.out.println(CYAN + "3 - Find Vehicles By Type" + RESET);
            System.out.println(CYAN + "4 - Find Vehicles By Make/Model" + RESET);
            System.out.println(CYAN + "5 - Find Vehicles By Year" + RESET);
            System.out.println(CYAN + "6 - Find Vehicles By Price" + RESET);
            System.out.println(CYAN + "7 - Find Vehicles By Mileage" + RESET);
            System.out.println(CYAN + "8 - Add Vehicle" + RESET);
            System.out.println(CYAN + "9 - Remove Vehicle" + RESET);
            System.out.println(CYAN + "10 - Sell Vehicle" + RESET);
            System.out.println(CYAN + "11 - Lease Vehicle" + RESET);
            System.out.println(RED + "12 - Admin" + RESET);
            System.out.println(RED + "99 - Exit" + RESET);
            System.out.println("Enter your choice:");


            choice = scanner.nextInt();
            switch (choice) {

                case 1:
                    processAllVehiclesRequest();
                    break;
                case 2:
                    processGetByColorRequest();
                    break;
                case 3:
                    processGetByTypeRequest();
                    break;
                case 4:
                    processGetByMakeModelRequest();
                    break;
                case 5:
                    processGetByYearRequest();
                    break;

                case 6:
                    processGetByPriceRequest();
                    break;

                case 7:
                    processGetByMileageRequest();
                    break;
                case 8:
                    processAddVehicleRequest();
                    break;
                case 9:
                    processRemoveVehicleRequest();
                    break;
                case 10:
                    processSalesContractRequest();
                    break;

                case 11:
                    processLeaseContractRequest();
                    break;
                case 12:
                    adminLogin();
                    break;


                case 99:
                    System.out.println("Goodbye");
                    break;

                default:
                    System.out.println("Invalid choice");

            }

        }
    }

    public void processAllVehiclesRequest() {

        displayVehicles(dealership.getAllVehicles());

    }

    public void processGetByColorRequest() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter color:");//by color

        String color = scanner.nextLine();

        List<Vehicle> vehicles =
                dealership.getVehiclesByColor(color);

        displayVehicles(vehicles);
        System.out.println(YELLOW +
                "\nPress Enter to continue..."
                + RESET);

        scanner.nextLine();

    }

    public void processGetByTypeRequest() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter vehicle type:");

        String vehicleType = scanner.nextLine();

        List<Vehicle> vehicles =
                dealership.getVehiclesByType(vehicleType);

        displayVehicles(vehicles);
        System.out.println(YELLOW +
                "\nPress Enter to continue..."
                + RESET);

        scanner.nextLine();

    }

    public void processGetByMakeModelRequest() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter make:");
        String make = scanner.nextLine();

        System.out.println("Enter model:");
        String model = scanner.nextLine();

        List<Vehicle> vehicles =
                dealership.getVehiclesByMakeModel(make, model);

        displayVehicles(vehicles);
        System.out.println(YELLOW +
                "\nPress Enter to continue..."
                + RESET);

        scanner.nextLine();
    }

    public void processGetByYearRequest() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter minimum year:");
        int minYear = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter maximum year:");
        int maxYear = scanner.nextInt();
        scanner.nextLine();

        List<Vehicle> vehicles =
                dealership.getVehiclesByYear(minYear, maxYear);

        displayVehicles(vehicles);
        System.out.println(YELLOW +
                "\nPress Enter to continue..."
                + RESET);

        scanner.nextLine();

    }

    public void processGetByPriceRequest() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter minimum price:");
        double minPrice = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Enter maximum price:");
        double maxPrice = scanner.nextDouble();
        scanner.nextLine();

        List<Vehicle> vehicles =
                dealership.getVehiclesByPrice(minPrice, maxPrice);

        displayVehicles(vehicles);
        System.out.println(YELLOW +
                "\nPress Enter to continue..."
                + RESET);

        scanner.nextLine();

    }

    public void processGetByMileageRequest() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter minimum mileage:");
        int minMileage = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter maximum mileage:");
        int maxMileage = scanner.nextInt();
        scanner.nextLine();

        List<Vehicle> vehicles =
                dealership.getVehiclesByMileage(minMileage, maxMileage);

        displayVehicles(vehicles);
        System.out.println(YELLOW +
                "\nPress Enter to continue..."
                + RESET);

        scanner.nextLine();

    }

    public void processAddVehicleRequest() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter VIN:");
        int vin = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter year:");
        int year = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter make:");
        String make = scanner.nextLine();

        System.out.println("Enter model:");
        String model = scanner.nextLine();

        System.out.println("Enter vehicle type:");
        String vehicleType = scanner.nextLine();

        System.out.println("Enter color:");
        String color = scanner.nextLine();

        System.out.println("Enter odometer:");
        int odometer = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter price:");
        double price = scanner.nextDouble();
        scanner.nextLine();

        Vehicle vehicle = new Vehicle(
                vin,
                year,
                make,
                model,
                vehicleType,
                color,
                odometer,
                price
        );

        dealership.addVehicle(vehicle);
        DealershipFileManager fileManager =
                new DealershipFileManager();

        fileManager.saveDealership(dealership);

        System.out.println(GREEN +
                "\nVehicle added successfully!\n"
                + RESET);

    }

    public void processRemoveVehicleRequest() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter VIN of vehicle to remove:");

        int vin = scanner.nextInt();
        scanner.nextLine();

        dealership.removeVehicle(vin);
        DealershipFileManager fileManager =
                new DealershipFileManager();

        fileManager.saveDealership(dealership);

        System.out.println(GREEN +
                "\nVehicle removed successfully!\n"
                + RESET);

    }

    public void displayVehicles(List<Vehicle> vehicles) {

        if (vehicles.isEmpty()) {

            System.out.println(RED +
                    "\nNo vehicles found.\n"
                    + RESET);
            return;
        }

        System.out.println(GREEN +
                "\nVehicles Found: " + vehicles.size()
                + RESET);

        for (Vehicle vehicle : vehicles) {

            System.out.println(YELLOW +
                    "-----------------------------------");
            System.out.println(vehicle);
            System.out.println(
                    "-----------------------------------"
                            + RESET);

        }

    }

    public void processSalesContractRequest() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter VIN:");

        int vin = scanner.nextInt();
        scanner.nextLine();

        Vehicle vehicle =
                dealership.getVehicleByVin(vin);

        if (vehicle == null) {

            System.out.println("Vehicle not found.");
            return;
        }

        System.out.println("Enter date:");
        String date = scanner.nextLine();

        System.out.println("Enter customer name:");
        String customerName = scanner.nextLine();

        System.out.println("Enter customer email:");
        String customerEmail = scanner.nextLine();

        System.out.println("Finance? (true/false)");
        boolean finance = scanner.nextBoolean();

        SalesContract contract =
                new SalesContract(
                        date,
                        customerName,
                        customerEmail,
                        vehicle,
                        finance
                );

        ContractFileManager manager =
                new ContractFileManager();

        manager.saveContract(contract);

        System.out.println("Sales contract saved.");
    }

    public void processLeaseContractRequest() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter VIN:");

        int vin = scanner.nextInt();
        scanner.nextLine();

        Vehicle vehicle =
                dealership.getVehicleByVin(vin);

        if (vehicle == null) {

            System.out.println("Vehicle not found.");
            return;
        }

        System.out.println("Enter date:");
        String date = scanner.nextLine();

        System.out.println("Enter customer name:");
        String customerName = scanner.nextLine();

        System.out.println("Enter customer email:");
        String customerEmail = scanner.nextLine();

        LeaseContract contract =
                new LeaseContract(
                        date,
                        customerName,
                        customerEmail,
                        vehicle,
                        BigDecimal.ZERO,
                        BigDecimal.ZERO
                );

        ContractFileManager manager =
                new ContractFileManager();

        manager.saveContract(contract);

        System.out.println("Lease contract saved.");
    }

    public void adminLogin() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter password:");

        String password = scanner.nextLine();

        if (password.equals("iqra123")) {

            showContracts();
        } else {

            System.out.println("Wrong password.");
        }
    }

    public void showContracts() {

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(
                                    "src/main/resources/contracts.txt"
                            )
                    );

            String line;

            while ((line = reader.readLine()) != null) {

                System.out.println(line);
            }

            reader.close();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    private void init() {
        DealershipFileManager fileManager = new DealershipFileManager();
        dealership = fileManager.getDealership();

    }
}
