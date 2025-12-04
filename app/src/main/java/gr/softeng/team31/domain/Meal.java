package gr.softeng.team31.domain;

import java.util.HashMap;
import java.util.Map;

public class Meal {
    private final String date;
    private int totalCalories;
    private final Map<Food, Integer> ingredients; // Key=Food object, Value=Quantity in grams

    public Meal(String type, String date) {
        // e.g., "Breakfast", "Lunch"
        this.date = date;
        this.ingredients = new HashMap<>();
        this.totalCalories = 0;
    }

    /**
     * Προσθέτει μια τροφή (ως συστατικό) στο γεύμα.
     */
    public void addFood(Food food, int quantityInGrams) {
        this.ingredients.put(food, quantityInGrams);
        calculateTotalCalories();
    }

    /**
     * Υπολογίζει το άθροισμα των θερμίδων από όλα τα συστατικά.
     */
    private void calculateTotalCalories() {
        int sum = 0;
        for (Map.Entry<Food, Integer> entry : ingredients.entrySet()) {
            Food food = entry.getKey();
            int quantity = entry.getValue();
            sum += food.calculateCalories(quantity);
        }
        this.totalCalories = sum;
    }

    // Getters
    public int getTotalCalories() {
        return totalCalories;
    }

    public String getDate() {
        return date;
    }
}
// ...