package Application;

public class Victim implements Comparable<Victim> {
    private String victimId;
    private String location;
    private int severityScore; // 1 to 10

    public Victim(String victimId, String location, int severityScore) {
        this.victimId = victimId;
        this.location = location;
        setSeverityScore(severityScore);
    }

    @Override
    public int compareTo(Victim other) {
        // Descending order: Higher severity processed first
        return Integer.compare(other.getSeverityScore(), this.severityScore);
    }

    // Getters and Setters
    public String getVictimId() { return victimId; }
    public String getLocation() { return location; }
    
    public int getSeverityScore() { return severityScore; }
    public void setSeverityScore(int severityScore) {
        if (severityScore >= 1 && severityScore <= 10) {
            this.severityScore = severityScore;
        } else {
            throw new IllegalArgumentException("Severity score must be between 1 and 10.");
        }
    }
}