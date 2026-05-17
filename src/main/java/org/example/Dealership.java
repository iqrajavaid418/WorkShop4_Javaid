package org.example;

import java.util.ArrayList;
import java.util.List;

public class Dealership {
    String name ;
    String address;
    String phone;
    List<Vehicle> inventory;

    public Dealership(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;

        inventory=new ArrayList<>();
    }
    public void addVehicle(Vehicle vehicle){
        inventory.add(vehicle);
    }
    public List<Vehicle>getAllVehicles(){
        return inventory;
    }
    public List<Vehicle> getVehiclesByColor(String color) {

        List<Vehicle> matchingVehicles = new ArrayList<>();

        for (Vehicle vehicle : inventory) {

            if (vehicle.getColor().equalsIgnoreCase(color)) {

                matchingVehicles.add(vehicle);

            }
        }

        return matchingVehicles;
    }
    public List<Vehicle> getVehiclesByType(String vehicleType) {

        List<Vehicle> matchingVehicles = new ArrayList<>();

        for (Vehicle vehicle : inventory) {

            if (vehicle.getVehicleType().equalsIgnoreCase(vehicleType)) {

                matchingVehicles.add(vehicle);

            }
        }

        return matchingVehicles;
    }

    public List<Vehicle> getVehiclesByMakeModel(String make, String model) {

        List<Vehicle> matchingVehicles = new ArrayList<>();

        for (Vehicle vehicle : inventory) {

            if (vehicle.getMake().equalsIgnoreCase(make)
                    && vehicle.getModel().equalsIgnoreCase(model)) {

                matchingVehicles.add(vehicle);

            }
        }

        return matchingVehicles;
    }
    public List<Vehicle> getVehiclesByYear(int minYear, int maxYear) {

        List<Vehicle> matchingVehicles = new ArrayList<>();

        for (Vehicle vehicle : inventory) {

            if (vehicle.getYear() >= minYear
                    && vehicle.getYear() <= maxYear) {

                matchingVehicles.add(vehicle);

            }
        }

        return matchingVehicles;
    }

    public List<Vehicle> getVehiclesByPrice(double minPrice, double maxPrice) {

        List<Vehicle> matchingVehicles = new ArrayList<>();

        for (Vehicle vehicle : inventory) {

            if (vehicle.getPrice() >= minPrice
                    && vehicle.getPrice() <= maxPrice) {

                matchingVehicles.add(vehicle);

            }
        }

        return matchingVehicles;
    }

    public List<Vehicle> getVehiclesByMileage(int minMileage, int maxMileage) {

        List<Vehicle> matchingVehicles = new ArrayList<>();

        for (Vehicle vehicle : inventory) {

            if (vehicle.getOdometer() >= minMileage
                    && vehicle.getOdometer() <= maxMileage) {

                matchingVehicles.add(vehicle);

            }
        }

        return matchingVehicles;
    }
    public void removeVehicle(int vin) {

        Vehicle vehicleToRemove = null;

        for (Vehicle vehicle : inventory) {

            if (vehicle.getVin() == vin) {

                vehicleToRemove = vehicle;

            }
        }

        inventory.remove(vehicleToRemove);

    }

    public Vehicle getVehicleByVin(int vin) {

        for (Vehicle vehicle : inventory) {

            if (vehicle.getVin() == vin) {

                return vehicle;
            }
        }

        return null;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<Vehicle> getInventory() {
        return inventory;
    }

}
