/*
 * Program: SalesAnalysis (Q2)
 * Author:  Kalab Habtamu
 * Course:  COSC112 - Computer Science I
 *
 * Stores 4 weeks of sales for 3 sales representatives in a 2D double array,
 * then calculates each representative's total, the company total,
 * and the representative with the highest total sales.
 */

public class SalesAnalysis {
    public static void main(String[] args) {

        // Rows = representatives, columns = weeks 1-4
        double[][] weeklySales = {
            {1200.50, 1350.00, 980.75, 1500.25},   // Representative 1
            {1100.00, 1425.50, 1300.00, 1250.75},  // Representative 2
            {950.25, 1050.00, 1600.50, 1400.00}    // Representative 3
        };

        final int NUMBER_OF_REPS = weeklySales.length;
        final int NUMBER_OF_WEEKS = weeklySales[0].length;

        double[] repTotals = new double[NUMBER_OF_REPS];
        double companyTotal = 0;

        // Display the weekly sales table
        System.out.println("===== Weekly Sales =====");
        System.out.printf("%-18s", "Representative");
        for (int week = 0; week < NUMBER_OF_WEEKS; week++) {
            System.out.printf("%12s", "Week " + (week + 1));
        }
        System.out.printf("%12s%n", "Total");

        // Nested loops: add up each representative's sales (row totals)
        for (int rep = 0; rep < NUMBER_OF_REPS; rep++) {
            System.out.printf("%-18s", "Representative " + (rep + 1));
            for (int week = 0; week < NUMBER_OF_WEEKS; week++) {
                repTotals[rep] += weeklySales[rep][week];
                System.out.printf("%12.2f", weeklySales[rep][week]);
            }
            System.out.printf("%12.2f%n", repTotals[rep]);
            companyTotal += repTotals[rep];
        }

        // Find the representative with the highest total
        int topRep = 0;
        for (int rep = 1; rep < NUMBER_OF_REPS; rep++) {
            if (repTotals[rep] > repTotals[topRep]) {
                topRep = rep;
            }
        }

        System.out.println();
        for (int rep = 0; rep < NUMBER_OF_REPS; rep++) {
            System.out.printf("Total sales for Representative %d: $%,.2f%n", rep + 1, repTotals[rep]);
        }
        System.out.printf("Company total sales: $%,.2f%n", companyTotal);
        System.out.printf("Highest total sales: Representative %d with $%,.2f%n",
                topRep + 1, repTotals[topRep]);
    }
}
