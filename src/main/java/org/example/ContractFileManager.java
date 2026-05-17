package org.example;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ContractFileManager {
    public void saveContract(Contract contract) {
        String line = "";
        if (contract instanceof SalesContract) {
            line = "SALE|"
                    + contract.getDate() + "|"
                    + contract.getCustomerName() + "|"
                    + contract.getCustomerEmail() + "|"
                    + contract.getVehicleSold().getVin() + "|"
                    + contract.getVehicleSold().getYear() + "|"
                    + contract.getVehicleSold().getMake() + "|"
                    + contract.getVehicleSold().getModel();
            SalesContract sales =
                    (SalesContract) contract;

            System.out.println("Saving sales contract");

        }
        else if (contract instanceof LeaseContract) {
            line = "LEASE|"
                    + contract.getDate() + "|"
                    + contract.getCustomerName() + "|"
                    + contract.getCustomerEmail() + "|"
                    + contract.getVehicleSold().getVin() + "|"
                    + contract.getVehicleSold().getYear() + "|"
                    + contract.getVehicleSold().getMake() + "|"
                    + contract.getVehicleSold().getModel();
            LeaseContract lease =
                    (LeaseContract) contract;

            System.out.println("Saving lease contract");
        }
        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(
                                    "src/main/resources/contracts.txt",
                                    true
                            )
                    );

            writer.write(line);

            writer.newLine();

            writer.close();

        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
