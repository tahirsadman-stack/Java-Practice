import java.util.Scanner;
import java.util.Arrays;
public class Array {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		// dataType[] arrayName = new dataType[size]
		
		int[] a1 = new int[5];
		
		for(int i=0;i<a1.length;i++) {
			
			a1[i] = sc.nextInt();
		}
		
		// dataType arrayName[] = new dataType[size]
		
		int a2[] = new int[5];
		
		int one[] = {1,16,5,11,9};
		
		double a4[][] = new double[2][2];
		
		int two[][]= {
				{1,2},
				{3,4}
		};
		
		int three[][][] = {
				{
					{5,6},
					{7,8}
				},
				{
					{9,10},
					{11,12}
				}
		};
		
		
		for(int i=0;i<two.length;i++) 
		{
			for(int j=0;j<two[i].length;j++) 
			{
			System.out.print(two[i][j]+" ");
			}
			System.out.println("");
		}
		
		System.out.println(" one-d "+Arrays.toString(one));
		Arrays.sort(one);
		System.out.println(" one-d "+Arrays.toString(one));
		
		
		//for-each loop
		for(int element:one) {
			System.out.print(element+" ");
		}
		
		for(int row[]:two) 
		{
			for(int element:row) 
			{
				System.out.print(element+" ");
			}
			System.out.println("");
		}
		
		for(int slice[][]:three) 
		{
			for(int row[]: slice) 
			{
				for(int element: row) 
				{
					System.out.print(element+" ");
				}
				System.out.println("");
			}
		}
		
	}

}
