/*
 * Program: MatrixAddition (Q3)
 * Author:  Kalab Habtamu
 * Course:  COSC112 - Computer Science I
 *
 * Adds two 3 x 3 integer matrices element by element and stores
 * the sums in a third 2D array, then displays all three matrices.
 */

public class MatrixAddition {
    public static void main(String[] args) {

        int[][] matrixA = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] matrixB = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };

        final int SIZE = 3;
        int[][] resultMatrix = new int[SIZE][SIZE];

        // Nested loops: add corresponding elements
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                resultMatrix[row][col] = matrixA[row][col] + matrixB[row][col];
            }
        }

        displayMatrix("Matrix A:", matrixA);
        displayMatrix("Matrix B:", matrixB);
        displayMatrix("Result (A + B):", resultMatrix);
    }

    // Displays a title followed by the matrix, one row per line
    public static void displayMatrix(String title, int[][] matrix) {
        System.out.println(title);
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.printf("%4d", matrix[row][col]);
            }
            System.out.println();
        }
        System.out.println();
    }
}
