import java.util.Scanner;

public class ClassworkLab04 {
//Task 01
    public static String grade(int score) {
        if (score >= 90 && score <= 100) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else if (score >= 0) {
            return "F";
        } else {
            return "Invalid Score";
        }
    }

//Task 02 
    public static int max(int a, int b) {
        if(a>b) {
        	return a;
        }else {
        	return b;
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("TASK:01 OF CLASSWORK FROM LAB 04");
        System.out.println();
        
        System.out.print("Enter the score: ");
        int score = scan.nextInt();
        String grade = grade(score);
        System.out.println("Your Grade is: " + grade);
        
        System.out.println();
        System.out.println("TASK:02 OF CLASSWORK FROM LAB 04");
        System.out.println();
        
        System.out.println("\nEnter two integers to find the max:");
        int m = scan.nextInt();
        int n = scan.nextInt();
        System.out.println("The max number is: " + max(m, n));
    }
}