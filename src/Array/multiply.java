package Array;

public class multiply {

    // Method to print matrix
    static void printMatrix(int M[][], int rowSize, int colSize) {
        for (int i = 0; i < rowSize; i++) {
            for (int j = 0; j < colSize; j++) {
                System.out.print(M[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Method to multiply matrices
    static void matrixMultiply(int A[][], int row1, int col1,
                               int B[][], int row2, int col2) {

        // Check condition
        if (col1 != row2) {
            System.out.println("Multiplication not possible");
            return;
        }

        int C[][] = new int[row1][col2];

        // Multiplication logic
        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < col2; j++) {
                C[i][j] = 0;
                for (int k = 0; k < col1; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        // Print result
        System.out.println("\nResultant Matrix:");
        printMatrix(C, row1, col2);
    }

    public static void main(String args[]) {

        int row1 = 4, col1 = 4;
        int row2 = 4, col2 = 4;


        int A[][] = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 2, 4, 9},
                {12, 3, 4, 8}
        };

        int B[][] = {
                {7, 8, 4, 2},
                {9, 10, 8, 5},
                {8, 9, 5, 4},
                {11, 12, 13, 14}
        };

//        int row1 = 4, col1 = 4;
//        int row2 = 4, col2 = 4;

        System.out.println("Matrix A:");
        printMatrix(A, row1, col1);

        System.out.println("\nMatrix B:");
        printMatrix(B, row2, col2);

        // Call multiplication function
        matrixMultiply(A, row1, col1, B, row2, col2);
    }
}
