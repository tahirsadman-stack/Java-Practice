public class Main {
    public static void main(String[] args) {
        // Creating two Knight Objects
        Knight knight1 = new Knight("Arthur", 10, 100, 50);
        Knight knight2 = new Knight("Lancelot", 12, 110, 45);

        // The first knight blocks an attack
        knight1.blockAttack();

        // The second knight boosts his defense
        knight2.boostDefense();
    }
}