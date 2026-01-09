package gr.softeng.team31.domain;

import java.io.Serializable;
/**
 * Σκοπός: Περιγράφει ένα συγκεκριμένο τρόφιμο.
 * Περιλαμβάνει το όνομα και τις θερμίδες ανά 100 γραμμάρια,
 * παρέχοντας μεθόδους για τον υπολογισμό θερμίδων βάσει ποσότητας.
 */

public class Food implements Serializable {

    private static final long serialVersionUID = 1L;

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
    public String getName() {
        return name;
    }

    public int getCaloriesPer100g() {
        return caloriesPer100g;
    }
}
