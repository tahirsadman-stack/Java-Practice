import java.util.Random;

public class RandomDataGenerator {

    private static final Random RANDOM = new Random();

    private static final String[] FIRST_NAMES = {
        "James", "John", "Robert", "Michael", "William",
        "David", "Richard", "Joseph", "Thomas", "Charles",
        "Daniel", "Matthew", "Anthony", "Mark", "Andrew",
        "Emily", "Olivia", "Sophia", "Emma", "Charlotte",
        "Amelia", "Isabella", "Mia", "Ava", "Grace"
    };

    private static final String[] LAST_NAMES = {
        "Smith", "Johnson", "Brown", "Taylor", "Anderson",
        "Thomas", "Jackson", "White", "Harris", "Martin",
        "Thompson", "Garcia", "Martinez", "Robinson", "Clark",
        "Lewis", "Walker", "Hall", "Allen", "Young"
    };

    /**
     * Returns a random English full name.
     * Example: "Emily Johnson"
     */
    public static String generateRandomName() {
        String first = FIRST_NAMES[RANDOM.nextInt(FIRST_NAMES.length)];
        String last = LAST_NAMES[RANDOM.nextInt(LAST_NAMES.length)];
        return first + " " + last;
    }

    /**
     * Returns a random CGPA between 2.00 and 4.00
     * rounded to 2 decimal places.
     * Example: 3.78
     */
    public static double generateRandomCGPA() {
        double cgpa = 2.0 + (2.0 * RANDOM.nextDouble());
        return Math.round(cgpa * 100.0) / 100.0;
    }
}