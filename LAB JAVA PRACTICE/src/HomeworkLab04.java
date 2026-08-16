import java.util.Scanner;

public class HomeworkLab04 {
//Task 01
    public static long sumOfSquares(int n) {
        long sum = 0;
        for (long i = 1; i <= n; i++) {
        	sum +=  i * i;
        }
        return sum;
    }
// Task 02
    public static long factorial(int n) {
        long fact = 1;
        int i = 1;
        while (i <= n) {
            fact *= i;
            i++;
        }
        return fact;
    }
// Task 03
    public static int sumOfDigits(int n) {
        int sum = 0;
        n = Math.abs(n); 
        do {
            sum += (n % 10);
            n /= 10;
        } while (n > 0);
        return sum;
    }
// Task 04
    public static boolean isPrime(long n) { 
        if (n <= 1) {
        	return false;
        }
        long i = 2;
        while (i * i <= n) { 
            if (n % i == 0) {
            	return false;
            }
            i++;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("TASK:01 OF HOMEWORK FROM LAB 04");
        System.out.println();
        
        System.out.print("Enter n for sum of squares: ");
        System.out.println("Result: " + sumOfSquares(scan.nextInt()));
        
        System.out.println();
        System.out.println("TASK:02 OF HOMEWORK FROM LAB 04");
        System.out.println();
        
        System.out.print("Enter n for factorial: ");
        System.out.println("Result: " + factorial(scan.nextInt()));
        
        System.out.println();
        System.out.println("TASK:03 OF HOMEWORK FROM LAB 04");
        System.out.println();
        
        System.out.print("Enter number for sum of digits: ");
        System.out.println("Result: " + sumOfDigits(scan.nextInt()));
        
        System.out.println();
        System.out.println("TASK:04 OF HOMEWORK FROM LAB 04");
        System.out.println();
        
        System.out.print("Enter number to check prime: ");
        System.out.println(isPrime(scan.nextLong()) ? "It is prime." : "It is not prime.");

    }
}