class MartialArtist extends Combatant {
    public MartialArtist() {
        super();
    }

    public MartialArtist(String name, int health) {
        super(name, health);
    }

    @Override
    public void performSpecialMove(Combatant k) {
        int totalDamage = 10 + (int)(5 * Math.random());
        System.out.println(this.getName() + " has performed the Majhi Smacker to " + k.getName() + " by " + totalDamage + " points.");
        
        k.healthDeplete(totalDamage);
        
        if (k.getHealth() <= 0) {
            System.out.println(this.getName() + " wins");
        }
    }
}