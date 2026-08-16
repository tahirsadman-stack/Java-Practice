public class ClassworkLab05 {
	
    public static int calculate(int a, int b) {
        return a + b;
    }
    public static int calculate(int a, int b, int c) {
        return a * b * c;
    }
    public static double calculate(double a, String op) {
        if (op.equalsIgnoreCase("square")) {
            return a * a;
        } else if (op.equalsIgnoreCase("cube")) {
            return a * a * a;
        }
        return 0; 
    }
    public static double calculate(double a, double b, String op) {
        switch (op.toLowerCase()) {
            case "add": return a + b;
            case "subtract": return a - b;
            case "multiply": return a * b;
            case "divide": return (b != 0) ? (a / b) : 0;
            default: return 0;
        }
    }

    public static void main(String[] args) {
    	System.out.println("CLASSWORK TASKS FROM LAB 05");
    	System.out.println();
        System.out.println("Sum (2, 3): " + calculate(2, 3));
        System.out.println("Product (2, 3, 4): " + calculate(2, 3, 4));
        System.out.println("Square (5.0): " + calculate(5.0, "square"));
        System.out.println("Divide (10.0, 2.0): " + calculate(10.0, 2.0, "divide"));
    }
}