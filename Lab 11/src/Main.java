public class Main {
    public static void main(String[] args) {
        
        MartialArtist k1 = new MartialArtist("Sujon Majhi", 100);
        SuperSoldier k2 = new SuperSoldier("Vikram Rathore", 100);

        System.out.println("--- BATTLE 1: Martial Artist vs Super Soldier ---");
        k1.displayDetails();
        k2.displayDetails();
        System.out.println("-------------------------------------------------");

        
        while (k1.getHealth() > 0 && k2.getHealth() > 0) {
            int choice = (int) Math.ceil(Math.random() * 2);
            
            if (choice == 1) {
                k1.performSpecialMove(k2);
            } else {
                k2.performSpecialMove(k1);
            }
        }

        
        Combatant kw;
        if (k1.getHealth() > 0) {
            kw = k1;
        } else {
            kw = k2;
        }
        kw.recover();

        
        SuperAgent tiger = new SuperAgent("Tiger", 100);

        System.out.println("\n--- BATTLE 2: Winner vs Super Agent ---");
        System.out.println("A new challenger approaches: " + tiger.getName());
        System.out.println("---------------------------------------");

        while (kw.getHealth() > 0 && tiger.getHealth() > 0) {
            int choice = (int) Math.ceil(Math.random() * 2);
            
            if (choice == 1) {
                kw.performSpecialMove(tiger);
            } else {
                tiger.performSpecialMove(kw);
            }
        }
    }
}