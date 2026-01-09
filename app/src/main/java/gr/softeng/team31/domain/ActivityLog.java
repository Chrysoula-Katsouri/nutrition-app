package gr.softeng.team31.domain;

import java.io.Serializable;
/**
 * Σκοπός: Καταγράφει την εκτέλεση μιας δραστηριότητας από τον χρήστη.
 * Συνδέει μια δραστηριότητα (Activity) με τη διάρκεια και την ημερομηνία,
 * υπολογίζοντας τις συνολικές θερμίδες που κάηκαν.
 */

public class ActivityLog implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Activity activity;
    private final double durationHours;
    private final String date;
    private int burnedCalories;

    public ActivityLog(Activity activity, double durationHours, String date) {
        if (activity == null) {
            throw new IllegalArgumentException("Activity cannot be null");
        }
        this.activity = activity;
        this.durationHours = durationHours;
        this.date = date;
        calculateBurnedCalories();
    }

    /** Υπολογίζει τις καμένες θερμίδες. */
    private void calculateBurnedCalories() {
        this.burnedCalories =
                (int) Math.round(activity.getCaloriesPerHour() * durationHours);
    }

    // ---------------- GETTERS ----------------

    public int getBurnedCalories() {
        return burnedCalories;
    }

    public String getDate() {
        return date;
    }

    public Activity getActivity() {
        return activity;
    }

    public double getDurationHours() {
        return durationHours;
    }
}
