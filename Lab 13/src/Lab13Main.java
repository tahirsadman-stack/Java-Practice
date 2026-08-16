// 1. The Interface
interface Pokemon {
    // Methods in an interface are implicitly public and abstract
    void setName(String name);
    String getName();
    int getLevel();
    void levelUp();
    void attack();
    void displayInfo();
}

// 2. Base abstract class to reduce repeated code (Optional but highly recommended for clean code)
// Instead of writing getName, setName, and levelUp in all 6 classes, we can share it!
abstract class BasePokemon implements Pokemon {
    protected String name;
    protected int level;

    public BasePokemon(String name, int level) {
        this.name = name;
        this.level = level;
    }

    @Override
    public void setName(String name) { this.name = name; }
    @Override
    public String getName() { return name; }
    @Override
    public int getLevel() { return level; }
    
    @Override
    public void levelUp() { 
        this.level++; 
        System.out.println(name + " leveled up to " + level + "!");
    }

    // A helper method to generate the random attack choice (1 to 3) as per homework instructions
    protected int getAttackChoice() {
        return (int) Math.ceil(3 * Math.random());
    }
}

// 3. Implementing the specific types
class FirePokemon extends BasePokemon {
    public FirePokemon(String name, int level) { super(name, level); }

    @Override
    public void attack() {
        int choice = getAttackChoice();
        if (choice == 1) System.out.println(name + " has used Ember");
        else if (choice == 2) System.out.println(name + " has used Fire Spin");
        else System.out.println(name + " has used Flame Charge");
    }

    @Override
    public void displayInfo() { System.out.println("Name: " + name + "\nType: Fire\nLevel: " + level + "\n"); }
}

class WaterPokemon extends BasePokemon {
    public WaterPokemon(String name, int level) { super(name, level); }

    @Override
    public void attack() {
        int choice = getAttackChoice();
        if (choice == 1) System.out.println(name + " has used Water Gun");
        else if (choice == 2) System.out.println(name + " has used Bubble");
        else System.out.println(name + " has used Aqua Jet");
    }

    @Override
    public void displayInfo() { System.out.println("Name: " + name + "\nType: Water\nLevel: " + level + "\n"); }
}

class GrassPokemon extends BasePokemon {
    public GrassPokemon(String name, int level) { super(name, level); }

    @Override
    public void attack() {
        int choice = getAttackChoice();
        if (choice == 1) System.out.println(name + " has used Vine Whip");
        else if (choice == 2) System.out.println(name + " has used Razor Leaf");
        else System.out.println(name + " has used Leech Seed");
    }

    @Override
    public void displayInfo() { System.out.println("Name: " + name + "\nType: Grass\nLevel: " + level + "\n"); }
}

class ElectricPokemon extends BasePokemon {
    public ElectricPokemon(String name, int level) { super(name, level); }

    @Override
    public void attack() {
        int choice = getAttackChoice();
        if (choice == 1) System.out.println(name + " has used Thunder Shock");
        else if (choice == 2) System.out.println(name + " has used Shock Wave");
        else System.out.println(name + " has used Charge Beam");
    }

    @Override
    public void displayInfo() { System.out.println("Name: " + name + "\nType: Electric\nLevel: " + level + "\n"); }
}

class FlyingPokemon extends BasePokemon {
    public FlyingPokemon(String name, int level) { super(name, level); }

    @Override
    public void attack() {
        int choice = getAttackChoice();
        if (choice == 1) System.out.println(name + " has used Wing Attack");
        else if (choice == 2) System.out.println(name + " has used Gust");
        else System.out.println(name + " has used Drill Peck");
    }

    @Override
    public void displayInfo() { System.out.println("Name: " + name + "\nType: Flying\nLevel: " + level + "\n"); }
}

class FightingPokemon extends BasePokemon {
    public FightingPokemon(String name, int level) { super(name, level); }

    @Override
    public void attack() {
        int choice = getAttackChoice();
        if (choice == 1) System.out.println(name + " has used Low Sweep");
        else if (choice == 2) System.out.println(name + " has used Mach Punch");
        else System.out.println(name + " has used Double Kick");
    }

    @Override
    public void displayInfo() { System.out.println("Name: " + name + "\nType: Fighting\nLevel: " + level + "\n"); }
}

// 4. Main Class
public class Lab13Main {
    public static void main(String[] args) {
        // Creating an array of the interface type to easily loop through them!
        Pokemon[] team = {
            new FirePokemon("Charmander", 5),
            new WaterPokemon("Squirtle", 5),
            new GrassPokemon("Bulbasaur", 5),
            new ElectricPokemon("Pikachu", 5),
            new FlyingPokemon("Pidgey", 5),
            new FightingPokemon("Machop", 5)
        };

        System.out.println("--- POKEMON INFORMATION ---");
        for (Pokemon p : team) {
            p.displayInfo();
        }

        System.out.println("--- BATTLE TIME ---");
        // We run the attacks multiple times to see the random choices
        for(int i = 0; i < 3; i++) {
            System.out.println("Round " + (i+1) + ":");
            for (Pokemon p : team) {
                p.attack();
            }
            System.out.println();
        }
    }
}