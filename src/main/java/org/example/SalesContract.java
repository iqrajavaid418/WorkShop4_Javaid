package org.example;

import java.math.BigDecimal;

public class SalesContract extends Contract {
    private boolean finance;
public SalesContract(String date,String customerName,String customerEmail,Vehicle vehicleSold,boolean finance){
    super(date,customerName,customerEmail,vehicleSold);

    this.finance=finance;

}
public boolean isFinance(){
    return finance;
}
public void setFinance(boolean finance){
    this.finance=finance;
}
    @Override
    public BigDecimal getTotalPrice() {

        BigDecimal price = getVehicleSold().getPrice();

        BigDecimal salesTax =
                price.multiply(BigDecimal.valueOf(0.05));

        BigDecimal recordingFee =
                BigDecimal.valueOf(100);

        BigDecimal processingFee;

        if (price.compareTo(BigDecimal.valueOf(10000)) < 0) {

            processingFee = BigDecimal.valueOf(295);

        }
        else {

            processingFee = BigDecimal.valueOf(495);
        }

        return price
                .add(salesTax)
                .add(recordingFee)
                .add(processingFee);
    }

    @Override
    public BigDecimal getMonthlyPayment() {
        return BigDecimal.ZERO;
    }
}
