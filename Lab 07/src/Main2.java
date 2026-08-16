public class Main2 {
    public static void main(String[] args) {
        
        Square square1 = new Square();
        System.out.println("--- Default Square ---");
        System.out.println("Side: " + square1.getSide());
        System.out.println("Area: " + square1.getArea());
        System.out.println("Perimeter: " + square1.getPerimeter());
        System.out.println("Diagonal: " + square1.getDiagonal());

        Square square2 = new Square(5.0);
        System.out.println("\n--- Parameterized Square (Side = 5.0) ---");
        System.out.println("Side: " + square2.getSide());
        System.out.println("Area: " + square2.getArea());
        System.out.println("Perimeter: " + square2.getPerimeter());
        System.out.println("Diagonal: " + square2.getDiagonal());
        
        square2.setSide(10.0);
        System.out.println("\n--- After changing side to 10.0 ---");
        System.out.println("New Area: " + square2.getArea());
    }
}
