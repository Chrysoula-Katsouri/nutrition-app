package gr.softeng.team31.domain;

public class Activity {
    private final String type; // e.g., "Running", "Swimming"
    private final double caloriesPerHour;

    public Activity(String type, double caloriesPerHour) {
        this.type = type;
        this.caloriesPerHour = caloriesPerHour;
    }

    // Getters
    public String getType() { return type; }
    public double getCaloriesPerHour() { return caloriesPerHour; }
}
