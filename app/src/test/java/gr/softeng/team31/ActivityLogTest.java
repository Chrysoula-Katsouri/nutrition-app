package gr.softeng.team31;

import gr.softeng.team31.domain.Activity;
import gr.softeng.team31.domain.ActivityLog;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

/**
 * JUnit Tests για την κλάση ActivityLog.
 * Ελέγχει τον υπολογισμό των καμένων θερμίδων.
 */
public class ActivityLogTest {

    /**
     * Ελέγχει τον υπολογισμό για ακέραια ώρα (1.0h).
     * 500 kcal/h * 1.0 h = 500 kcal
     */
    @Test
    public void calculateBurnedCalories_OneHour() {
        // Δημιουργία Activity: Περπάτημα (500 kcal/h)
        Activity walking = new Activity("Περπάτημα", 500.0);

        // Δημιουργία ActivityLog για 1 ώρα
        ActivityLog log = new ActivityLog(walking, 1.0, "2025-12-04");

        assertEquals("Ο υπολογισμός για 1 ώρα είναι λανθασμένος.",
                500, log.getBurnedCalories());
    }

    /**
     * Ελέγχει τον υπολογισμό για μισή ώρα (0.5h).
     * 700 kcal/h * 0.5 h = 350 kcal
     */
    @Test
    public void calculateBurnedCalories_HalfHour() {
        // Δημιουργία Activity: Τρέξιμο (700 kcal/h)
        Activity running = new Activity("Τρέξιμο", 700.0);

        // Δημιουργία ActivityLog για 0.5 ώρες
        ActivityLog log = new ActivityLog(running, 0.5, "2025-12-04");

        assertEquals("Ο υπολογισμός για μισή ώρα είναι λανθασμένος.",
                350, log.getBurnedCalories());
    }

    /**
     * Ελέγχει τον υπολογισμό που απαιτεί στρογγυλοποίηση.
     * 450 kcal/h * 1.35 h = 607.5 → 608 kcal
     */
    @Test
    public void calculateBurnedCalories_RoundingNeeded() {
        // Δημιουργία Activity: Ποδηλασία (450 kcal/h)
        Activity cycling = new Activity("Ποδηλασία", 450.0);

        // Δημιουργία ActivityLog για 1 ώρα και 21 λεπτά (1.35 ώρες)
        ActivityLog log = new ActivityLog(cycling, 1.35, "2025-12-04");

        assertEquals("Ο υπολογισμός με στρογγυλοποίηση είναι λανθασμένος.",
                608, log.getBurnedCalories());
    }

    @Test
    public void getBurnedCalories() {
    }

    @Test
    public void getDate() {
    }
}