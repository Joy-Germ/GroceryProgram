package grocery;

import java.util.Scanner;

// Grocery Bill Calculator Program
// Calculates monthly total and weekly average
// Applies coupon discount if valid

public class GroceryCalculator {

    // Single shared Scanner (fixes "never closed" warning)
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        // Run program steps in order
        double coupon = getCoupon();
        double[] weeks = getCosts();
        double[] results = calculateTotals(weeks, coupon);
        displayResults(results);
    }

    // Get and validate coupon
    public static double getCoupon() {

        System.out.print("Enter coupon (decimal like 0.10): ");
        double coupon = input.nextDouble();

        if (coupon > 1 || coupon <= 0) {
            coupon = 0.10;
        }

        return coupon;
    }

    // Get weekly grocery bills
    public static double[] getCosts() {
        double[] weeks = new double[4];

        System.out.print("Enter Week 1 bill: ");
        weeks[0] = input.nextDouble();

        System.out.print("Enter Week 2 bill: ");
        weeks[1] = input.nextDouble();

        System.out.print("Enter Week 3 bill: ");
        weeks[2] = input.nextDouble();

        System.out.print("Enter Week 4 bill: ");
        weeks[3] = input.nextDouble();

        return weeks;
    }

    // Perform calculations
    public static double[] calculateTotals(double[] weeks, double coupon) {

        double monthlyTotal = 0;

        for (double w : weeks) {
            monthlyTotal += w;
        }

        double weeklyAverage = monthlyTotal / 4;

        double monthlyWithCoupon = monthlyTotal - (monthlyTotal * coupon);
        double weeklyWithCoupon = monthlyWithCoupon / 4;

        return new double[] {
            monthlyTotal, 
            weeklyAverage,
            monthlyWithCoupon,
            weeklyWithCoupon
        };
    }

    // Display results
    public static void displayResults(double[] results) {

        System.out.println("\n--- GROCERY BILL RESULTS ---");

        System.out.println("Monthly Total (no coupon): " + results[0]);
        System.out.println("Weekly Average (no coupon): " + results[1]);

        System.out.println("Monthly Total (with coupon): " + results[2]);
        System.out.println("Weekly Average (with coupon): " + results[3]);
    }
}

