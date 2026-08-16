import java.text.DecimalFormat;

class FootballerHW {
    private String name;
    private String team;
    private String position;
    private int matches;
    private int goals;
    private int assists;

    public FootballerHW() {
        this.matches = 0;
        this.goals = 0;
        this.assists = 0;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTeam() { return team; }
    public void setTeam(String team) { this.team = team; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public void increaseMatches() { this.matches += 1; }
    public void increaseGoals(int additionalGoals) { this.goals += additionalGoals; }
    public void increaseAssists(int additionalAssists) { this.assists += additionalAssists; }

    
    public int getMatches() {
        return this.matches;
    }

    public double getAverageGoalsPerMatch() {
        if (matches == 0) return 0.0;
        double value = (double) goals / matches;
        
        DecimalFormat df = new DecimalFormat("0.00");
        String roundedValue = df.format(value);
        return Double.parseDouble(roundedValue);
    }

    public double getAverageAssistsPerMatch() {
        if (matches == 0) return 0.0;
        double value = (double) assists / matches;
        
        DecimalFormat df = new DecimalFormat("0.00");
        String roundedValue = df.format(value);
        return Double.parseDouble(roundedValue);
    }

    public double getAverageGoalContributionsPerMatch() {
        if (matches == 0) return 0.0;
        double value = (double) (goals + assists) / matches;
        
        DecimalFormat df = new DecimalFormat("0.00");
        String roundedValue = df.format(value);
        return Double.parseDouble(roundedValue);
    }

    public double getGoalsToAssistRatio() {
        if (assists == 0) return goals; 
        double value = (double) goals / assists;
        
        DecimalFormat df = new DecimalFormat("0.00");
        String roundedValue = df.format(value);
        return Double.parseDouble(roundedValue);
    }
}

