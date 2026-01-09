package gr.softeng.team31.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


/**
 * Σκοπός: Παρέχει υπηρεσίες υπολογισμού και ανάλυσης δεδομένων.
 * Υπολογίζει το θερμιδικό ισοζύγιο και παράγει συγκεντρωτικές εβδομαδιαίες
 * αναφορές για την πρόοδο του χρήστη.
 */
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    // -------------------- ΒΑΣΙΚΑ ΣΤΟΙΧΕΙΑ --------------------
    private final String gender;      // male / female
    private final int height;          // cm
    private double weight;             // kg
    private final int age;
    private final String goal;         // loss_0.5kg, maintenance, etc
    private final double activityFactor;

    // -------------------- ΥΠΟΛΟΓΙΣΜΟΙ --------------------
    private int targetCalories;
    private int bmr;

    // -------------------- ΚΑΤΑΓΡΑΦΕΣ --------------------
    private final List<Meal> meals;
    private final List<ActivityLog> activityLogs;
    private final List<WeightLog> weightHistory;

    // -------------------- CONSTRUCTOR --------------------
    public User(
            String name,            // κρατιέται για συμβατότητα, δεν αποθηκεύεται
            String gender,
            int height,
            double weight,
            int age,
            String goal,
            double activityFactor
    ) {
        this.gender = gender;
        this.height = height;
        this.weight = weight;
        this.age = age;
        this.goal = goal;
        this.activityFactor = activityFactor;

        this.meals = new ArrayList<>();
        this.activityLogs = new ArrayList<>();
        this.weightHistory = new ArrayList<>();

        calculateBMR();
        calculateDailyTarget();
    }

    // -----------------------------------------------------
    // ΥΠΟΛΟΓΙΣΜΟΙ ΣΤΟΧΩΝ
    // -----------------------------------------------------

    /** Υπολογισμός BMR (Mifflin-St Jeor). */
    public void calculateBMR() {
        double calculatedBMR;

        if (gender.equalsIgnoreCase("male")) {
            calculatedBMR = (10 * weight) + (6.25 * height) - (5 * age) + 5;
        } else {
            calculatedBMR = (10 * weight) + (6.25 * height) - (5 * age) - 161;
        }

        this.bmr = (int) Math.round(calculatedBMR);
    }

    /** Υπολογισμός ημερήσιου στόχου θερμίδων. */
    public void calculateDailyTarget() {
        if (bmr == 0) calculateBMR();

        int tdee = (int) Math.round(bmr * activityFactor);
        int goalAdjustment;

        switch (goal) {
            case "loss_1kg":   goalAdjustment = -1100; break;
            case "loss_0.5kg": goalAdjustment = -550;  break;
            case "gain_1kg":   goalAdjustment = 1100;  break;
            case "gain_0.5kg": goalAdjustment = 550;   break;
            case "maintenance":
            default:           goalAdjustment = 0;     break;
        }

        this.targetCalories = tdee + goalAdjustment;
    }

    // -----------------------------------------------------
    // ΚΑΤΑΓΡΑΦΕΣ
    // -----------------------------------------------------

    public void logMeal(Meal meal) {
        if (meal != null) {
            meals.add(meal);
        }
    }

    public void logActivity(ActivityLog log) {
        if (log != null) {
            activityLogs.add(log);
        }
    }

    public void logWeight(double newWeight, String date) {
        this.weight = newWeight;
        this.weightHistory.add(new WeightLog(date, newWeight));
    }

    // -----------------------------------------------------
    // GETTERS
    // -----------------------------------------------------

    public int getTargetCalories() {
        return targetCalories;
    }

    public int getBMR() {
        return bmr;
    }

    public List<Meal> getMeals() {
        return meals;
    }

    public List<ActivityLog> getActivityLogs() {
        return activityLogs;
    }

    public List<WeightLog> getWeightHistory() {
        return weightHistory;
    }

    public double getWeight() {
        return weight;
    }
}
