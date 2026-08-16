


class SuperSoldier extends Combatant {
    public SuperSoldier() {
        super();
    }

    public SuperSoldier(String name, int health) {
        super(name, health);
    }

    @Override
    public void performSpecialMove(Combatant k) {
        int totalDamage = 8 + (int)(10 * Math.random());
        System.out.println(this.getName() + " has caused " + totalDamage + " points to " + k.getName() + " by Jawan Punch.");
        
        k.healthDeplete(totalDamage);
        
        if (k.getHealth() <= 0) {
            System.out.println(this.getName() + " wins");
        }
    }
}



