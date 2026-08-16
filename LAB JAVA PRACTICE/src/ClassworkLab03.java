//Problems From Lab 02 Classwork
//Task 01 
import java.util.Scanner;

public class ClassworkLab03 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("PROBLEMS FROM LAB 03 CLASSWORK");
		System.out.println("TASK 01");
        System.out.print("Enter your name: ");
        String name = scan.next(); 
        char firstLetter = name.charAt(0);
        if (firstLetter == 'A' || firstLetter == 'E' || firstLetter == 'I' || firstLetter == 'O' || firstLetter == 'U') 
        {
            System.out.println("My name starts with a vowel");
        } 
        else
        {
            System.out.println("My name starts with a consonant");
        }
//Task 02
        System.out.println("TASK 02");  
        System.out.print("Enter an integer (n): ");
        int n = scan.nextInt();
        
        int sum = 0;
        int i = 0; 
        
        while (i <= n) {
            sum += i; 
            i++;     
        }
        
        System.out.println("The summation of numbers from 0 to " + n + " is: " + sum);

        
    }
}