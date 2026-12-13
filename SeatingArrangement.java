/*
 * Program: SeatingArrangement (Q1)
 * Author:  Kalab Habtamu
 * Course:  COSC112 - Computer Science I
 *
 * Stores the names of students in a classroom with 4 rows of 5 seats
 * using a 2D String array, displays the seating chart, and looks up
 * the student at a seat chosen by the user.
 */

import java.util.Scanner;

public class SeatingArrangement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int ROWS = 4;
        final int SEATS_PER_ROW = 5;
        String[][] seats = new String[ROWS][SEATS_PER_ROW];

        // Nested loops: enter the student's name for every seat
        System.out.println("Enter the name of the student for each seat.");
        System.out.println("(Rows are numbered 1-" + ROWS + ", seats are numbered 1-" + SEATS_PER_ROW + ")");
        for (int row = 0; row < ROWS; row++) {
            for (int seat = 0; seat < SEATS_PER_ROW; seat++) {
                System.out.print("Row " + (row + 1) + ", Seat " + (seat + 1) + ": ");
                seats[row][seat] = input.nextLine();
            }
        }

        // Nested loops: display the seating arrangement in 4 rows and 5 columns
        System.out.println();
        System.out.println("===== Seating Arrangement =====");
        System.out.printf("%-8s", "");
        for (int seat = 0; seat < SEATS_PER_ROW; seat++) {
            System.out.printf("%-12s", "Seat " + (seat + 1));
        }
        System.out.println();
        for (int row = 0; row < ROWS; row++) {
            System.out.printf("%-8s", "Row " + (row + 1));
            for (int seat = 0; seat < SEATS_PER_ROW; seat++) {
                System.out.printf("%-12s", seats[row][seat]);
            }
            System.out.println();
        }

        // Look up one seat (the user enters positions starting at 1)
        System.out.println();
        int chosenRow = readNumberInRange(input, "Enter a row number (1-" + ROWS + "): ", 1, ROWS);
        int chosenSeat = readNumberInRange(input, "Enter a seat number (1-" + SEATS_PER_ROW + "): ", 1, SEATS_PER_ROW);

        // Subtract 1 because array indexes start at 0
        String student = seats[chosenRow - 1][chosenSeat - 1];
        System.out.println("The student at Row " + chosenRow + ", Seat " + chosenSeat + " is " + student + ".");

        input.close();
    }

    // Keeps asking until the user enters a whole number between min and max
    public static int readNumberInRange(Scanner input, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                int number = input.nextInt();
                if (number >= min && number <= max) {
                    return number;
                }
            } else {
                input.next();   // discard the invalid entry
            }
            System.out.println("Error: Please enter a whole number from " + min + " to " + max + ".");
        }
    }
}
