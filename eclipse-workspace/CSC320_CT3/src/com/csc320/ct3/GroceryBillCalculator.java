package com.csc320.ct3;
import java.util.Scanner;

public class GroceryBillCalculator {

    public static void main(String[] args) {
        final int WEEKS_IN_MONTH = 4;
        final double DEFAULT_COUPON_RATE = 0.10;

        Scanner scnr = new Scanner(System.in);

        System.out.print("Enter coupon amount as a decimal (between 0.0 and 1.0): ");
        double couponRate = scnr.nextDouble();

        // Ensure coupon rate is between (0, 1]. Otherwise default to 10%.
        if (couponRate <= 0.0 || couponRate > 1.0) {
            couponRate = DEFAULT_COUPON_RATE;
            System.out.println("Coupon rate is invalid. Discount rate will default to 0.10 (10%).\n");
        }

        double monthlyTotal = 0.0;

        for (int week = 1; week <= WEEKS_IN_MONTH; week++) {
            System.out.printf("Enter grocery bill for week %s: ", week);
            double weeklyBill = scnr.nextDouble();

            while (weeklyBill < 0.0) {
                System.out.print("Negative value is invalid. Enter a positive grocery bill: ");
                weeklyBill = scnr.nextDouble();
            }

            monthlyTotal += weeklyBill;
        }

        double weeklyAverage = monthlyTotal / WEEKS_IN_MONTH;
        double discountMonthlyTotal = monthlyTotal * (1.0 - couponRate);
        double discountWeeklyAverage = discountMonthlyTotal / WEEKS_IN_MONTH;

        System.out.println();
        System.out.printf("Monthly total without coupon:	$%.2f%n", monthlyTotal);
        System.out.printf("Weekly average without coupon:	$%.2f%n", weeklyAverage);
        System.out.printf("Monthly total with coupon:	$%.2f%n", discountMonthlyTotal);
        System.out.printf("Weekly average with coupon:	$%.2f%n", discountWeeklyAverage);

        scnr.close();
    }
}