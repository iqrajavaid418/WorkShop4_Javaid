package org.example;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ContractFileManager {
    public void saveContract(Contract contract) {
        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(
                                    "src/main/resources/contracts.txt",
                                    true
                            )
                    );

            writer.write("TEST CONTRACT");

            writer.newLine();

            writer.close();

        }
        catch (IOException e) {
            e.printStackTrace();
        }

        if (contract instanceof SalesContract) {

            SalesContract sales =
                    (SalesContract) contract;

            System.out.println("Saving sales contract");

        }
        else if (contract instanceof LeaseContract) {

            LeaseContract lease =
                    (LeaseContract) contract;

            System.out.println("Saving lease contract");
        }
    }
}
