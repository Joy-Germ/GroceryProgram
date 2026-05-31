package grocery;

import java.util.Scanner;

// Grocery Bill Calculator Program
// Calculates monthly total and weekly average
// Applies coupon discount if valid

public class GroceryCalculator {

    // Single shared Scanner (fixes "never closed" warning)
    static Scanner input = new Scanner(System.in);

    // Shared variables
    static double coupon;
    static double week1, week2, week3, week4;
    static double monthlyTotal, weeklyAverage;
    static double monthlyWithCoupon, weeklyWithCoupon;

    public static void main(String[] args) {

        // Run program steps in order
        getCoupon();
        getCosts();
        calculateTotals();
        displayResults();
    }

    // Get and validate coupon
    public static void getCoupon() {

        System.out.print("Enter coupon (decimal like 0.10): ");
        coupon = input.nextDouble();

        if (coupon > 1 || coupon <= 0) {
            coupon = 0.10;
        }
    }

    // Get weekly grocery bills
    public static void getCosts() {

        System.out.print("Enter Week 1 bill: ");
        week1 = input.nextDouble();

        System.out.print("Enter Week 2 bill: ");
        week2 = input.nextDouble();

        System.out.print("Enter Week 3 bill: ");
        week3 = input.nextDouble();

        System.out.print("Enter Week 4 bill: ");
        week4 = input.nextDouble();
    }

    // Perform calculations
    public static void calculateTotals() {

        monthlyTotal = week1 + week2 + week3 + week4;

        weeklyAverage = monthlyTotal / 4;

        monthlyWithCoupon = monthlyTotal - (monthlyTotal * coupon);

        weeklyWithCoupon = monthlyWithCoupon / 4;
    }

    // Display results
    public static void displayResults() {

        System.out.println("\n--- GROCERY BILL RESULTS ---");

        System.out.println("Monthly Total (no coupon): " + monthlyTotal);
        System.out.println("Weekly Average (no coupon): " + weeklyAverage);

        System.out.println("Monthly Total (with coupon): " + monthlyWithCoupon);
        System.out.println("Weekly Average (with coupon): " + weeklyWithCoupon);
    }
}