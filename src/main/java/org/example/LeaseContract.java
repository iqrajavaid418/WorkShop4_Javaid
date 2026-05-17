package org.example;

import java.math.BigDecimal;

public class LeaseContract extends Contract{
    private BigDecimal expectedEndingValue;
    private BigDecimal leaseFee;

    public LeaseContract(String date, String customerName, String customerEmail, Vehicle vehicleSold, BigDecimal expectedEndingValue, BigDecimal leaseFee) {
        super(date, customerName, customerEmail, vehicleSold);
        this.expectedEndingValue = expectedEndingValue;
        this.leaseFee = leaseFee;
    }

    public BigDecimal getExpectedEndingValue() {
        return expectedEndingValue;
    }

    public void setExpectedEndingValue(BigDecimal expectedEndingValue) {
        this.expectedEndingValue = expectedEndingValue;
    }

    public BigDecimal getLeaseFee() {
        return leaseFee;
    }

    public void setLeaseFee(BigDecimal leaseFee) {
        this.leaseFee = leaseFee;
    }
    @Override
    public BigDecimal getTotalPrice() {

        BigDecimal price =
                BigDecimal.valueOf(
                        getVehicleSold().getPrice()
                );

        expectedEndingValue =
                price.multiply(BigDecimal.valueOf(0.50));

        leaseFee =
                price.multiply(BigDecimal.valueOf(0.07));

        return price.add(leaseFee);
    }
    @Override
    public BigDecimal getMonthlyPayment() {

        BigDecimal totalPrice = getTotalPrice();

        return totalPrice.divide(
                BigDecimal.valueOf(36),
                2,
                java.math.RoundingMode.HALF_UP
        );
    }


}
