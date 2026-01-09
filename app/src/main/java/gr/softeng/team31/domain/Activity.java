package gr.softeng.team31.domain;

import java.io.Serializable;
/**
 * Σκοπός: Ορίζει έναν τύπο φυσικής δραστηριότητας.
 * Περιέχει το όνομα της δραστηριότητας και τον ρυθμό καύσης θερμίδων ανά ώρα.
 */

public class Activity implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String type; // e.g., Running, Swimming
    private final double caloriesPerHour;

    public Activity(String type, double caloriesPerHour) {
        this.type = type;
        this.caloriesPerHour = caloriesPerHour;
    }

    // Getters
    public String getType() {
        return type;
    }

    public double getCaloriesPerHour() {
        return caloriesPerHour;
    }
}
