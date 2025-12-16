package com.klu.ecops.service;

import com.klu.discount.DiscountPolicy;  

public class Calculation implements Taxable {    
    private final DiscountPolicy discount;       
    private final double taxRate;                

    public Calculation(DiscountPolicy discount, double taxRate) {
        this.discount = discount;
        this.taxRate = taxRate;
    }

    @Override
    public double calculateTax(double amount) {
        return amount * taxRate;
    }

    public Result compute(double subtotal) {
        double afterDiscount = discount.applyDiscount(subtotal);
        double tax = calculateTax(afterDiscount);
        double finalAmount = afterDiscount + tax;
        return new Result(subtotal, discount.name(), afterDiscount, taxRate, tax, finalAmount);
    }

    public static class Result {
        public final double subtotal;
        public final String discountName;
        public final double amountAfterDiscount;
        public final double taxRate;
        public final double taxAmount;
        public final double finalAmount;

        public Result(double subtotal, String discountName,
                      double amountAfterDiscount, double taxRate,
                      double taxAmount, double finalAmount) {
            this.subtotal = subtotal;
            this.discountName = discountName;
            this.amountAfterDiscount = amountAfterDiscount;
            this.taxRate = taxRate;
            this.taxAmount = taxAmount;
            this.finalAmount = finalAmount;
        }

        public String summary() {
            return new StringBuilder()
                .append("Subtotal        : ").append(String.format("%.2f", subtotal)).append("\n")
                .append("Discount        : ").append(discountName).append("\n")
                .append("After Discount  : ").append(String.format("%.2f", amountAfterDiscount)).append("\n")
                .append("Tax (").append((int)(taxRate * 100)).append("%)     : ")
                .append(String.format("%.2f", taxAmount)).append("\n")
                .append("Final Amount    : ").append(String.format("%.2f", finalAmount)).append("\n")
                .toString();
        }
    }
}
