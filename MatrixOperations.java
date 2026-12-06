import java.util.Scanner;
public class MatrixOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows, cols;

        // Input matrix size
        System.out.print("Enter number of rows: ");
        rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        cols = sc.nextInt();

        int[][] A = new int[rows][cols];
        int[][] B = new int[rows][cols];
        int[][] Sum = new int[rows][cols];
        int[][] Product = new int[rows][cols];

        // Input first matrix
        System.out.println("Enter elements of First Matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                A[i][j] = sc.nextInt();
            }
        }
      // Input second matrix
        System.out.println("Enter elements of Second Matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                B[i][j] = sc.nextInt();
            }
        }
        // Matrix Addition
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Sum[i][j] = A[i][j] + B[i][j];
            }
        }
        // Matrix Multiplication (only for square matrices)
        if (rows == cols) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    Product[i][j] = 0;
                    for (int k = 0; k < cols; k++) {
                        Product[i][j] += A[i][k] * B[k][j];
                    }
                }
            }
        }
        // Display Addition Result
        System.out.println("\nMatrix Addition:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(Sum[i][j] + " ");
            }
            System.out.println();
        }
        // Display Multiplication Result
        if (rows == cols) {
            System.out.println("\nMatrix Multiplication:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print(Product[i][j] + " ");
                }
                System.out.println();
            }
        } else {
            System.out.println("\nMatrix multiplication is possible only for square matrices in this program.");
        }
        sc.close();
    }
}
