import java.util.Scanner;

public class WarehouseSystem {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        // Task 1: Security Login (Demonstrating do-while, !=, ||)
        int id = 101;
        int pass = 2026;
        int flag = 0;
        
        do {
            System.out.println("--- WAREHOUSE SECURITY LOGIN ---");
            System.out.print("Enter Security ID: ");
            int idScan = sc.nextInt();
            System.out.print("Enter Passcode: ");
            int passScan = sc.nextInt();
            
            if (idScan != id || passScan != pass) {
                System.out.println("Access Denied! Try again.\n");
            } else {
                System.out.println("Access Granted! Welcome Operator.\n");
                flag = 1;
            }
            
        } while (flag == 0);
        
        // Task 2: Item Intake (Demonstrating while, +=)
        System.out.println("--- ITEM INTAKE ---");
        int count = 1;
        double basePrice = 0;
        
        System.out.print("How many items are being processed? ");
        int itemNum = sc.nextInt();
        
        while (count <= itemNum) {
            System.out.print("Enter price for item " + count + ": ");
            basePrice += sc.nextDouble(); 
            count++;
        }
        
        // Task 6: The Progress Bar Visualizer (Demonstrating for loop)
        System.out.println();
        System.out.print("Processing Order: [");
        for (int i = 1; i <= 10; i++) {
            System.out.print("=");
        }
        System.out.println("] 100% Done!\n");
        
        // Task 3: Shipping & Tax Calculations (Demonstrating *, /, %)
        double tax = basePrice * 0.15;
        int crates = itemNum / 5;
        int remCrates = itemNum % 5;
        double shipCost;	
        
        if (remCrates > 0) {
            shipCost = (crates + 1) * 10;
        } else {
            shipCost = crates * 10;
        }
        
        // Task 4: Loyalty Discount (Demonstrating ternary ?:, relational >=, and -=)
        double discount = (basePrice >= 500) ? 50.00 : 5.00;
        
        double total = basePrice + tax + shipCost;
        total -= discount; 
        
        // Task 5: Security Hash Token (Demonstrating bitwise shift <<)
        int hash = (int) total << 2;
        
        // Final Itemized Receipt
        System.out.println("--- FINAL ITEMISED RECEIPT ---");
        System.out.println("Items Processed: " + itemNum);
        System.out.printf("Base Items Total: $%.2f\n", basePrice);
        System.out.printf("Tax Applied (15%%): $%.2f\n", tax); 
        System.out.println("Crates Used: " + crates + " (Remainder items: " + remCrates + ")");
        System.out.printf("Shipping Fees: $%.2f\n", shipCost);
        System.out.printf("Loyalty Discount Applied: -$%.2f\n", discount);
        System.out.println("-----------------------------------------");
        System.out.printf("FINAL TOTAL OWED: $%.2f\n", total);
        System.out.println("SECURITY HASH TOKEN: " + hash);
        System.out.println("-----------------------------------------");
        
        sc.close(); 
    }
}