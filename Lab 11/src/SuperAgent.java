class SuperAgent extends Combatant {
    public SuperAgent() {
        super();
    }

    public SuperAgent(String name, int health) {
        super(name, health);
    }

    @Override
    public void performSpecialMove(Combatant k) {
        int totalDamage = 9 + (int)(8 * Math.random());
        System.out.println(this.getName() + " has struck " + k.getName() + " with the Tiger Drive Shot and caused " + totalDamage + " points.");
        
        k.healthDeplete(totalDamage);
        
        if (k.getHealth() <= 0) {
            System.out.println(this.getName() + " wins");
        }
    }
}
