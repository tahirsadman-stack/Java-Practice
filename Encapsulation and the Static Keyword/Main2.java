
public class Main2 {
	
	int x =5;
	
	static int y = 10;
	
	public static int sum(int a,int b) {
		return a+b;
	}
	
	public int multiply(int a,int b) {
		sum(a,b);

		return a*b*this.x;
		
	}

	public static void main(String[] args) {
		
		System.out.println("Static methods can call other static methods");
		System.out.println(sum(5,7));
		System.out.println("Static methods can call other static variables");
		System.out.println(sum(5,y));
		System.out.println("Static methods cannot call non-static methods");
//		System.out.println(multiply(5,7));
//		System.out.println("Static methods cannot call non-static variables");
//		System.out.println(multiply(5,7));
//		System.out.println(sum(x,y));
		
		
		
		Main2  m1 = new Main2();
		m1.multiply(5,7);
//		m1.sum(x, y);
		System.out.println(Math.max(5, 7));

	}

}
