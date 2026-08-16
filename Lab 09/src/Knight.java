class Knight extends RPGCharacter {
    private int defensePoints;

    // Default constructor
    public Knight() {
        super();
        this.defensePoints = 0;
    }

    // Parameterized constructor
    public Knight(String name, int level, int healthPoints, int defensePoints) {
        super(name, level, healthPoints);
        this.defensePoints = defensePoints;
    }

    // Getters and Setters for defensePoints
    public int getDefensePoints() { return defensePoints; }
    public void setDefensePoints(int defensePoints) { this.defensePoints = defensePoints; }

    // Method to block an attack
    public void blockAttack() {
        System.out.println(getName() + " has blocked an attack");
    }

    // Method to boost defense
    public void boostDefense() {
        this.defensePoints += 10;
        System.out.println("Defense Boost successful for " + getName());
    }
}