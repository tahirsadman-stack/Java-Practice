public class Main1 {
	
    public static void main(String[] args) {
        Student student1 = new Student();
        
        Student student2 = new Student("Alice Smith", "2410001", 3.8);
        
        student1.setGPA(3.5);
        
        System.out.println("--- Student 1 Details ---");
        student1.displayStudentInfo();
        
        System.out.println("\n--- Student 2 Details ---");
        student2.displayStudentInfo();
    }
}