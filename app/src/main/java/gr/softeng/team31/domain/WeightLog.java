package gr.softeng.team31.domain;

import java.io.Serializable;
/**
 * Σκοπός: Αποθηκεύει μια καταγραφή του σωματικού βάρους του χρήστη.
 * Διατηρεί την τιμή του βάρους σε κιλά και την ημερομηνία της μέτρησης.
 */
public class WeightLog implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String date;
    private final double weight; // kg

    public WeightLog(String date, double weight) {
        this.date = date;
        this.weight = weight;
    }

    // Getters
    public double getWeight() {
        return weight;
    }

    public String getDate() {
        return date;
    }
}
