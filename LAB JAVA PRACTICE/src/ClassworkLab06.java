import java.util.Scanner;

public class ClassworkLab06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // task 1
        System.out.println("TASK 01 OF CLASSWORK FROM LAB 06");
        int[] arr1 = new int[10];
        int sum1 = 0;
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter integer " + (i + 1) + ": ");
            arr1[i] = input.nextInt();
            sum1 += arr1[i];
        }
        System.out.println("Average: " + (sum1 / 10.0));

        // task 2
        System.out.println("TASK 02 OF CLASSWORK FROM LAB 06");
        int[][] matrix = {
            {4, 2, 7, 6},
            {3, 7, 9, -5},
            {2, 12, 3, 2},
            {-1, 4, -3, 9}
        };

        for (int i = 0; i < 4; i++) {
            int rowSum = 0;
            for (int j = 0; j < 4; j++) {
                rowSum += matrix[i][j];
            }
            System.out.println("Sum of row " + i + ": " + rowSum);
        }

        for (int j = 0; j < 4; j++) {
            int colSum = 0;
            for (int i = 0; i < 4; i++) {
                colSum += matrix[i][j];
            }
            System.out.println("Sum of column " + j + ": " + colSum);
        }

        int diag1Sum = 0;
        int diag2Sum = 0;
        for (int i = 0; i < 4; i++) {
            diag1Sum += matrix[i][i];
            diag2Sum += matrix[i][3 - i];
        }
        System.out.println("Sum of top-left to bottom-right diagonal: " + diag1Sum);
        System.out.println("Sum of top-right to bottom-left diagonal: " + diag2Sum);
        
        input.close();
    }
}