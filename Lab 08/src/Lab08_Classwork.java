import java.util.Scanner;
public class Lab08_Classwork {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Create Player 1[cite: 2]
        FootballerCW p1 = new FootballerCW();
        p1.setName("Kylian Mbappe");
        p1.setTeam("PSG");
        p1.setPosition("Left-Winger");

        // Create Player 2[cite: 2]
        FootballerCW p2 = new FootballerCW();
        p2.setName("Erling Haaland");
        p2.setTeam("Manchester City");
        p2.setPosition("Center-Forward");

        // Simulate 3 matches[cite: 2]
        for (int i = 1; i <= 3; i++) {
            System.out.println("\n--- Match " + i + " ---");
            p1.increaseMatches();
            p2.increaseMatches();
            
            System.out.print("Enter Kylian Mbappe's goals for Match " + i + ": ");
            p1.increaseGoals(sc.nextInt());
            System.out.print("Enter Kylian Mbappe's assists for Match " + i + ": ");
            p1.increaseAssists(sc.nextInt());
            
            System.out.print("Enter Erling Haaland's goals for Match " + i + ": ");
            p2.increaseGoals(sc.nextInt());
            System.out.print("Enter Erling Haaland's assists for Match " + i + ": ");
            p2.increaseAssists(sc.nextInt());
        }
        
        System.out.println("\n--- Final Comparison ---");
        // Compare their goals and assists[cite: 2]
        p1.compareStats(p2);
        
        sc.close();
    }
}