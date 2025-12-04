package gr.softeng.team31.domain;

public class Food {

    private final String name;
    private final int caloriesPer100g;

    public Food(String name, int caloriesPer100g, String category) {
        this.name = name;
        this.caloriesPer100g = caloriesPer100g;
    }

    /** Υπολογίζει τις θερμίδες για συγκεκριμένη ποσότητα. */
    public int calculateCalories(int quantityInGrams) {
        double ratio = (double) quantityInGrams / 100.0;
        return (int) Math.round(this.caloriesPer100g * ratio);
    }

    // Getters
    public String getName() { return name; }
    public int getCaloriesPer100g() { return caloriesPer100g; }
}
