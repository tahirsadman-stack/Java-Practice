//Problems From Lab 02 Homework
//Task 01 
import java.util.Scanner;

public class HomeworkLab02 {
	public static void main(String[] args) {
		System.out.println("PROBLEMS FROM LAB 02 HOMEWORK");
		Scanner scan = new Scanner(System.in);
        String name = "Tahir Sadman Ahmed";       
//TASK 02
        System.out.println("Enter 3 exam scores: ");
        double exam1 = scan.nextDouble();
        double exam2 = scan.nextDouble();
        double exam3 = scan.nextDouble();
//Task 03
        double avgScore = (exam1 + exam2 + exam3) / 3.0;
//Task 04
        System.out.printf("Name: %s, Recent Average Score: %.2f\n\n", name, avgScore);
//Task 05
        System.out.println("Enter the amount of points gained: ");
        double points = scan.nextDouble();        
        double finalPoints = Math.pow(points, 0.5); 
        System.out.printf("Points raised to the power of half: %.2f\n", finalPoints);
        
    }
}
