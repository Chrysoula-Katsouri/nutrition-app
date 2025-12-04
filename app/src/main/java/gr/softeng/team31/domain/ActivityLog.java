package gr.softeng.team31.domain;

public class ActivityLog {
    private final Activity activity;
    private final double durationHours;
    private final String date;
    private int burnedCalories; // Καμένες θερμίδες

    public ActivityLog(Activity activity, double durationHours, String date) {
        this.activity = activity;
        this.durationHours = durationHours;
        this.date = date;
        calculateBurnedCalories();
    }

    /** Υπολογίζει τις συνολικές καμένες θερμίδες. */
    private void calculateBurnedCalories() {
        this.burnedCalories = (int) Math.round(activity.getCaloriesPerHour() * this.durationHours);
    }

    // Getters
    public int getBurnedCalories() { return burnedCalories; }
    public String getDate() { return date; }
    // ...
}
