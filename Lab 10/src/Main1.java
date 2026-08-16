public class Main1 {
    public static void main(String[] args) {
        
        System.out.println("--- Testing Employee ---");
        // Creating a standard Employee
        Employee emp1 = new Employee("John Doe", 50000.0);
        emp1.displayInfo();
        
        // Calculating a 10% bonus for the employee (0.10)
        double empBonus = emp1.calculateBonus(0.10);
        System.out.println("Calculated Bonus: " + empBonus); 
        // Expected: 50000 * 0.10 = 5000.0

        System.out.println("\n--- Testing Manager ---");
        // Creating a Manager with a department and 5 employees under them
        Manager mgr1 = new Manager("Alice Smith", 80000.0, "Engineering", 5);
        mgr1.displayInfo();
        
        // Calculating a 10% bonus for the manager (0.10)
        double mgrBonus = mgr1.calculateBonus(0.10);
        System.out.println("Calculated Bonus: " + mgrBonus); 
        // Expected: (80000 * 0.10) + (500 * 5) = 8000 + 2500 = 10500.0
    }
}