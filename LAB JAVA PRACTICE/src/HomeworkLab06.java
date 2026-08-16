import java.util.Scanner;
import java.util.Arrays;

public class HomeworkLab06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // task 1
        System.out.println("TASK 01 OF HOMEWORK FROM LAB 06");
        int[] arr2 = new int[20];
        for (int i = 0; i < 20; i++) {
            System.out.print("Enter integer " + (i + 1) + ": ");
            arr2[i] = input.nextInt();
        }
        Arrays.sort(arr2);
        // Since the array size is 20 (even), median is the average of the 10th and 11th elements (indices 9 and 10).
        double median = (arr2[9] + arr2[10]) / 2.0;
        System.out.println("Median of the array: " + median);

        // task 2
        System.out.println("TASK 02 OF HOMEWORK FROM LAB 06");
        int[][] marks = new int[4][5];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Enter marks for Student " + (i + 1) + ", Subject " + (j + 1) + ": ");
                    int mark = input.nextInt();
                    if (mark >= 0 && mark <= 100) {
                        marks[i][j] = mark;
                        break;
                    } else {
                        System.out.println("Invalid input. Marks must be between 0 and 100.");
                    }
                }
            }
        }

        System.out.println("\n--- Tabular Result ---");
        for (int i = 0; i < 4; i++) {
            System.out.print("Student " + (i + 1) + ":\t");
            for (int j = 0; j < 5; j++) {
                System.out.print(marks[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\n--- Average per Student ---");
        for (int i = 0; i < 4; i++) {
            int studentSum = 0;
            for (int j = 0; j < 5; j++) {
                studentSum += marks[i][j];
            }
            System.out.println("Student " + (i + 1) + " Average: " + (studentSum / 5.0));
        }

        System.out.println("\n--- Average per Subject ---");
        for (int j = 0; j < 5; j++) {
            int subjectSum = 0;
            for (int i = 0; i < 4; i++) {
                subjectSum += marks[i][j];
            }
            System.out.println("Subject " + (j + 1) + " Average: " + (subjectSum / 4.0));
        }

        System.out.println("\n--- Highest Earner per Subject ---");
        for (int j = 0; j < 5; j++) {
            int highestMark = -1;
            int topStudent = -1;
            for (int i = 0; i < 4; i++) {
                if (marks[i][j] > highestMark) {
                    highestMark = marks[i][j];
                    topStudent = i + 1;
                }
            }
            System.out.println("Subject " + (j + 1) + " Highest Mark: " + highestMark + " (Earned by Student " + topStudent + ")");
        }
        
        input.close();
    }
}