import java.util.Scanner;

public class Lab8_Homework {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        FootballerHW[] players = new FootballerHW[15];

        
        for (int i = 0; i < players.length; i++) {
            players[i] = new FootballerHW(); 
            
            System.out.println("--- Entering data for Player " + (i + 1) + " ---");
            
            System.out.print("Name: ");
            players[i].setName(sc.nextLine());
            
            System.out.print("Team: ");
            players[i].setTeam(sc.nextLine());
            
            System.out.print("Position: ");
            players[i].setPosition(sc.nextLine());

            
            for (int match = 1; match <= 10; match++) {
                players[i].increaseMatches();
                
                System.out.print("Match " + match + " - Enter goals: ");
                
                int goals = Integer.parseInt(sc.nextLine());
                players[i].increaseGoals(goals);
                
                System.out.print("Match " + match + " - Enter assists: ");
                
                int assists = Integer.parseInt(sc.nextLine());
                players[i].increaseAssists(assists);
            }
            
            System.out.println(); 
        }

        
        System.out.printf("%-15s | %-13s | %-11s | %-13s | %-24s | %-17s\n", 
                          "", "Total Matches", "Goals/Match", "Assists/Match", "Goal Contributions/Match", "Goals/Assist Ratio");
        
        for (int i = 0; i < players.length; i++) {
            System.out.printf("%-15s | %-13d | %-11.2f | %-13.2f | %-24.2f | %-17.2f\n", 
                              players[i].getName(), 
                              players[i].getMatches(), 
                              players[i].getAverageGoalsPerMatch(), 
                              players[i].getAverageAssistsPerMatch(), 
                              players[i].getAverageGoalContributionsPerMatch(), 
                              players[i].getGoalsToAssistRatio());
        }
        
        sc.close();
    }
}