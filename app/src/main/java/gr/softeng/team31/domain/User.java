package gr.softeng.team31.domain;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final String gender; // 'male' or 'female'
    private final int height; // cm
    private double weight; // kg (Τρέχον)
    private final int age;
    private final String goal; // e.g., "loss_0.5kg", "maintenance"
    private final double activityFactor;

    private int targetCalories;
    private int bmr;

    private final List<Meal> meals;
    private final List<ActivityLog> activityLogs;
    private final List<WeightLog> weightHistory;

    public User(String name, String gender, int height, double weight, int age, String goal, double activityFactor) {
        this.gender = gender;
        this.height = height;
        this.weight = weight;
        this.age = age;
        this.goal = goal;
        this.activityFactor = activityFactor;
        this.meals = new ArrayList<>();
        this.activityLogs = new ArrayList<>();
        this.weightHistory = new ArrayList<>();
        List<String> excludedFoods = new ArrayList<>();

        calculateBMR();
        calculateDailyTarget();
    }

    // -----------------------------------------------------------------
    // ΜΕΘΟΔΟΙ ΥΠΟΛΟΓΙΣΜΟΥ ΣΤΟΧΟΥ (Βάση R.3.1)
    // -----------------------------------------------------------------

    /** Υπολογίζει το BMR (Mifflin-St Jeor). */
    public void calculateBMR() {
        double calculatedBMR;
        if (this.gender.equalsIgnoreCase("male")) {
            calculatedBMR = (10 * this.weight) + (6.25 * this.height) - (5 * this.age) + 5;
        } else {
            calculatedBMR = (10 * this.weight) + (6.25 * this.height) - (5 * this.age) - 161;
        }
        this.bmr = (int) Math.round(calculatedBMR);
    }

    /** Υπολογίζει τον τελικό ημερήσιο στόχο θερμίδων (TDEE + Goal Adjustment). */
    public void calculateDailyTarget() {
        if (this.bmr == 0) calculateBMR();

        int tdee = (int) Math.round(this.bmr * this.activityFactor);
        int goalAdjustment = 0;

        switch (this.goal) {
            case "loss_1kg": goalAdjustment = -1100; break;
            case "loss_0.5kg": goalAdjustment = -550; break;
            case "gain_1kg": goalAdjustment = 1100; break;
            case "gain_0.5kg": goalAdjustment = 550; break;
            case "maintenance": default: goalAdjustment = 0; break;
        }

        this.targetCalories = tdee + goalAdjustment;
    }

    // -----------------------------------------------------------------
    // ΜΕΘΟΔΟΙ ΚΑΤΑΓΡΑΦΗΣ
    // -----------------------------------------------------------------

    public void logMeal(Meal meal) {
        this.meals.add(meal);
    }

    public void logActivity(ActivityLog log) {
        this.activityLogs.add(log);
    }

    public void logWeight(double newWeight, String date) {
        this.weight = newWeight; // Ενημέρωση τρέχοντος βάρους
        this.weightHistory.add(new WeightLog(date, newWeight));
    }

    // Getters
    public int getTargetCalories() { return targetCalories; }
    public int getBMR() { return bmr; }
    public List<Meal> getMeals() { return meals; }
    public List<ActivityLog> getActivityLogs() { return activityLogs; }
    public List<WeightLog> getWeightHistory() { return weightHistory; }
    // ...
}
