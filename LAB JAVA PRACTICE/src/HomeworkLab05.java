public class HomeworkLab05 {

//Task 01
    public static String convert(int n) {
        return Integer.toBinaryString(n);
    }

    public static int convert(double n) {
        return (int) Math.round(n);
    }

    public static int convert(char c) {
        return (int) c;
    }

//Task 02
    public static void printMessage() {
        System.out.println("Hello guys!");
    }

    public static void printMessage(String name) {
        System.out.println("I am " + name);
    }

    public static void printMessage(String message, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(message);
        }
    }

//Task 03
    public static double calculateArea(double base, double height) {
        return 0.5 * base * height;
    }

    public static double calculateArea(double b1, double b2, double height) {
        return ((b1 + b2) / 2.0) * height;
    }

    public static double calculateArea(double side) {
        return 6.0 * (side * side);
    }

    public static void main(String[] args) {
    	System.out.println("TASK:01 OF HOMEWORK FROM LAB 05");
    	System.out.println();
    	  
        System.out.println("Binary of 10: " + convert(10));
        System.out.println("Rounded 5.7: " + convert(5.7));
        System.out.println("ASCII of 'A': " + convert('A'));
        
        System.out.println();
        System.out.println("TASK:02 OF HOMEWORK FROM LAB 05");
        System.out.println();
   
        printMessage();
        printMessage("Tahir Sadman Ahmed");
        printMessage("Nice to meet you all", 3);
        
        System.out.println();
        System.out.println("TASK:03 OF HOMEWORK FROM LAB 05");
        System.out.println();
  
        System.out.println("Area of Triangle: " + calculateArea(5.0, 10.0));
        System.out.println("Area of Trapezium: " + calculateArea(5.0, 7.0, 4.0));
        System.out.println("Surface Area of Cube: " + calculateArea(3.0));
    }
}