//Problems From Lab 02 Classwork
//Task 01 
import java.util.Scanner;

public class ClassworkLab02 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.println("PROBLEMS FROM LAB 02 CLASSWORK");
		System.out.println("TASK 01");
		System.out.println("Enter Four Numbers: ");
		double 	n1 = scan.nextDouble(), 
				n2 = scan.nextDouble(), 
				n3 = scan.nextDouble(), 
				n4 = scan.nextDouble();
		double sum = (n1 + n2 + n3 + n4);
		System.out.printf("The summation of four numbers is: %.2f\n",sum);
//Task 02 
		System.out.println("TASK 02");
		System.out.println("Enter Three Numbers: ");
		float 	f1 = scan.nextFloat(), 
				f2 = scan.nextFloat(), 
				f3 = scan.nextFloat(); 
		float product = (f1 * f2 * f3);
		System.out.printf("The multiplication of three numbers is: %.2f\n",product);
		
//Task 03
		
	    System.out.println("TASK 03");
	    double diff = (sum-product);
		System.out.printf("The difference between the summation (found in task 1) and product (found in task 2) is: %.2f\n",diff);
//Task 04
		System.out.println("TASK 04");
		double avg = (sum + product)/2;
		double squareavg = (avg * avg);
		System.out.printf("The average of the summation (found in task 1) and product (found in task 2) is: %.2f\n",avg);
		System.out.printf("Square of the averege of sum and product is: %.2f\n",squareavg);
//Task 05
		System.out.println("TASK 05");
		double[] scores = new double[3];
		System.out.println("Enter Three Scores: ");
		for(int i = 0 ; i < scores.length ; i++) {
			scores[i] = scan.nextDouble();
		}
		double max = scores[0];
		double min = scores[0];
		for(int i = 1 ; i < scores.length ; i++) {
			if(max < scores[i]) {
				max = scores[i];
			}
			if(min > scores[i]) {
				min = scores[i];
			}
		}
		double avgmaxmin = (max + min)/2;
		System.out.printf("Maximum:%.2f\nMinimum:%.2f\nAverege:%.2f\n",max,min,avgmaxmin);
//Task 06
		 System.out.println("TASK 06");
		 System.out.print("Enter salaries for Feb, Mar, and Apr: ");
	        double salFeb = scan.nextDouble();
	        double salMar = scan.nextDouble();
	        double salApr = scan.nextDouble();
	        
	        double maxSal = Math.max(salFeb, Math.max(salMar, salApr));
	        double minSal = Math.min(salFeb, Math.min(salMar, salApr));
	        double roundedMax = Math.ceil(maxSal); 
	        double finalResult = roundedMax + (minSal / 2.0);
	        
	        System.out.printf("Rounded-up Max Salary: %.0f\n", roundedMax);
	        System.out.printf("Rounded Max + Half of Min: %.2f\n", finalResult);

	}

}
