package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class DealershipFileManager {
    public Dealership getDealership() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("src/main/resources/inventory.csv"));
            String firstLine = bufferedReader.readLine();
            String[] dealershipInfo = firstLine.split("\\|");

            Dealership dealership = new Dealership(
                    dealershipInfo[0],
                    dealershipInfo[1],
                    dealershipInfo[2]);
            String line;

            while ((line = bufferedReader.readLine()) != null) {

                String[] vehicleInfo = line.split("\\|");
//vehicleInfo
                Vehicle vehicle = new Vehicle(
                        Integer.parseInt(vehicleInfo[0]),
                        Integer.parseInt(vehicleInfo[1]),
                        vehicleInfo[2],
                        vehicleInfo[3],
                        vehicleInfo[4],
                        vehicleInfo[5],
                        Integer.parseInt(vehicleInfo[6]),
                        Double.parseDouble(vehicleInfo[7])
                );

                dealership.addVehicle(vehicle);
            }
            return dealership;
        } catch (Exception e) {
            e.getStackTrace();
        }
        return null;
    }

    public void saveDealership(Dealership dealership) {
        try {

            PrintWriter writer = new PrintWriter(
                    new FileWriter("src/main/resources/inventory.csv")
            );

            writer.println(
                    dealership.getName() + "|" +
                            dealership.getAddress() + "|" +
                            dealership.getPhone()
            );

            for (Vehicle vehicle : dealership.getAllVehicles()) {

                writer.println(
                        vehicle.getVin() + "|" +
                                vehicle.getYear() + "|" +
                                vehicle.getMake() + "|" +
                                vehicle.getModel() + "|" +
                                vehicle.getVehicleType() + "|" +
                                vehicle.getColor() + "|" +
                                vehicle.getOdometer() + "|" +
                                vehicle.getPrice()
                );
            }

            writer.close();

        } catch (Exception e) {

            e.printStackTrace();


        }
    }
}
