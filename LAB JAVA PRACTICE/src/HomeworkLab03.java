//Problems From Lab 03 Homework
//Task 01
import java.util.Scanner;

public class HomeworkLab03 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("PROBLEMS FROM LAB 03 HOMEWORK");
        System.out.println("TASK 01");
        System.out.println("Enter an integer: ");
        int num = scan.nextInt();
        int remainder = Math.abs(num % 2); 
        
        switch (remainder) {
            case 0:
                System.out.println(num + " is Even.");
                break;
            case 1:
                System.out.println(num + " is Odd.");
                break;
        }
//Task 02
        System.out.println("TASK 02");
        int rows = 5; 
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                if (j % 2 != 0) {
                    System.out.print("+ ");
                } else {
                    System.out.print("- ");
                }
            }
            System.out.println();
        }
//TASK 03
        System.out.println("TASK 03");
        System.out.println("Enter three integers: ");
        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = scan.nextInt();
        
        System.out.println("\nSelect an operation:");
        System.out.println("1 - Addition of numbers");
        System.out.println("2 - Subtraction of other numbers from the maximum");
        System.out.println("3 - Multiplication of numbers");
        System.out.print("Choice: ");
        int choice = scan.nextInt();
        
        switch (choice) {
            case 1:
                int sum = a + b + c;
                System.out.println("Result: " + sum);
                break;
                
            case 2:
                int max = Math.max(a, Math.max(b, c));
                int result;
                if (max == a) {
                    result = a - b - c;
                } else if (max == b) {
                    result = b - a - c;
                } else {
                    result = c - a - b;
                }
                
                System.out.println("Result: " + result);
                break;
                
            case 3:
                int product = a * b * c;
                System.out.println("Result: " + product);
                break;
                
            default:
                System.out.println("Invalid Input");
                break; 
        }

        
    }
}