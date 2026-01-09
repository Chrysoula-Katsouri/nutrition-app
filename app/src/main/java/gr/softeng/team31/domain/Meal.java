package gr.softeng.team31.domain;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
/**
 * Σκοπός: Διαχειρίζεται ένα μεμονωμένο γεύμα του χρήστη.
 * Αποθηκεύει τη λίστα των τροφίμων (Food) που καταναλώθηκαν και
 * υπολογίζει το σύνολο των θερμίδων του γεύματος.
 */

public class Meal implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String date;
    private int totalCalories;
    private final Map<Food, Integer> ingredients; // Food -> grams

    public Meal(String type, String date) {
        // type (Breakfast, Lunch κλπ) δεν αποθηκεύεται
        this.date = date;
        this.ingredients = new HashMap<>();
        this.totalCalories = 0;
    }

    /**
     * Προσθέτει μια τροφή στο γεύμα.
     */
    public void addFood(Food food, int quantityInGrams) {
        if (food != null && quantityInGrams > 0) {
            ingredients.put(food, quantityInGrams);
            calculateTotalCalories();
        }
    }

    /**
     * Υπολογίζει το σύνολο των θερμίδων.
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

    // ---------------- GETTERS ----------------

    public int getTotalCalories() {
        return totalCalories;
    }

    public String getDate() {
        return date;
    }
}
