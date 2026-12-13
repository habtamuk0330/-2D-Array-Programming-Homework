/*
 * Program: StudentGrades (Q4)
 * Author:  Kalab Habtamu
 * Course:  COSC112 - Computer Science I
 *
 * Stores the exam scores of 5 students in 3 courses in a 2D int array.
 * Displays the scores in a table, the average for each student,
 * the average for each course, and the highest score overall.
 */

import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int STUDENTS = 5;
        final int COURSES = 3;
        int[][] scores = new int[STUDENTS][COURSES];

        // Nested loops: enter every student's score for every course
        System.out.println("Enter whole-number scores from 0 to 100.");
        for (int student = 0; student < STUDENTS; student++) {
            for (int course = 0; course < COURSES; course++) {
                String prompt = "Student " + (student + 1) + ", Course " + (course + 1) + ": ";
                scores[student][course] = readScore(input, prompt);
            }
        }

        // Display the scores table with each student's average
        System.out.println();
        System.out.println("===== Examination Scores =====");
        System.out.printf("%-12s", "");
        for (int course = 0; course < COURSES; course++) {
            System.out.printf("%10s", "Course " + (course + 1));
        }
        System.out.printf("%10s%n", "Average");

        for (int student = 0; student < STUDENTS; student++) {
            int studentTotal = 0;
            System.out.printf("%-12s", "Student " + (student + 1));
            for (int course = 0; course < COURSES; course++) {
                System.out.printf("%10d", scores[student][course]);
                studentTotal += scores[student][course];
            }
            double studentAverage = (double) studentTotal / COURSES;
            System.out.printf("%10.2f%n", studentAverage);
        }

        // Course averages: outer loop over columns, inner loop over rows
        System.out.printf("%-12s", "Average");
        for (int course = 0; course < COURSES; course++) {
            int courseTotal = 0;
            for (int student = 0; student < STUDENTS; student++) {
                courseTotal += scores[student][course];
            }
            double courseAverage = (double) courseTotal / STUDENTS;
            System.out.printf("%10.2f", courseAverage);
        }
        System.out.println();

        // Find the highest score in the whole array
        int highestScore = scores[0][0];
        int highestStudent = 0;
        int highestCourse = 0;
        for (int student = 0; student < STUDENTS; student++) {
            for (int course = 0; course < COURSES; course++) {
                if (scores[student][course] > highestScore) {
                    highestScore = scores[student][course];
                    highestStudent = student;
                    highestCourse = course;
                }
            }
        }

        System.out.println();
        System.out.println("Highest score: " + highestScore
                + " (Student " + (highestStudent + 1) + ", Course " + (highestCourse + 1) + ")");

        input.close();
    }

    // Keeps asking until the user enters a whole number from 0 to 100
    public static int readScore(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                int score = input.nextInt();
                if (score >= 0 && score <= 100) {
                    return score;
                }
            } else {
                input.next();   // discard the invalid entry
            }
            System.out.println("Error: Score must be a whole number from 0 to 100.");
        }
    }
}
