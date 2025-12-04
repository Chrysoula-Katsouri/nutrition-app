package gr.softeng.team31;

import gr.softeng.team31.domain.User;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

/**
 * JUnit Tests για τους υπολογισμούς BMR και Ημερήσιου Στόχου Θερμίδων στην κλάση User.
 */
public class UserTest {

    // Βασικές παράμετροι χρήστη για έλεγχο
    private static final String NAME = "Δείγμα Χρήστη";
    private static final int HEIGHT = 180;
    private static final int AGE = 30;

    /**
     * Ελέγχει τον υπολογισμό BMR για Άνδρα.
     * Τύπος: (10 * βάρος) + (6.25 * ύψος) - (5 * ηλικία) + 5
     * BMR = (10*80) + (6.25*180) - (5*30) + 5 = 1780
     */
    @Test
    public void calculateBMR_Male() {
        double weight = 80.0;
        User maleUser = new User(NAME, "male", HEIGHT, weight, AGE, "maintenance", 1.2);

        maleUser.calculateBMR();

        assertEquals("Ο υπολογισμός BMR για άνδρα είναι λανθασμένος.",
                1780, maleUser.getBMR());
    }

    /**
     * Ελέγχει τον υπολογισμό BMR για Γυναίκα.
     * Τύπος: (10 * βάρος) + (6.25 * ύψος) - (5 * ηλικία) - 161
     * BMR = (10*65) + (6.25*170) - (5*30) - 161 = 1301.5
     */
    @Test
    public void calculateBMR_Female() {
        double weight = 65.0;
        int height = 170;
        User femaleUser = new User(NAME, "female", height, weight, 50, "maintenance", 1.2);

        femaleUser.calculateBMR();

        // επειδή το BMR είναι double, χρειάζεται delta
        assertEquals("Ο υπολογισμός BMR για γυναίκα είναι λανθασμένος.",
                1302, femaleUser.getBMR(), 0.1);
    }

    /**
     * Ελέγχει τον υπολογισμό του Ημερήσιου Στόχου για στόχο "Διατήρηση".
     * TDEE = 1780 * 1.2 = 2136
     */
    @Test
    public void calculateDailyTarget_Maintenance() {
        double weight = 80.0;
        double activityFactor = 1.2;

        User user = new User(NAME, "male", HEIGHT, weight, AGE, "maintenance", activityFactor);

        assertEquals("Ο στόχος για διατήρηση είναι λανθασμένος.",
                2136, user.getTargetCalories());
    }

    /**
     * Ελέγχει τον υπολογισμό του Ημερήσιου Στόχου για στόχο "Απώλεια 0.5kg".
     * TDEE = 2136 → 2136 - 550 = 1586
     */
    @Test
    public void calculateDailyTarget_Loss0_5kg() {
        double weight = 80.0;
        double activityFactor = 1.2;

        User user = new User(NAME, "male", HEIGHT, weight, AGE, "loss_0.5kg", activityFactor);

        assertEquals("Ο στόχος για απώλεια 0.5kg είναι λανθασμένος.",
                1586, user.getTargetCalories());
    }

    /**
     * Ελέγχει τον υπολογισμό του Ημερήσιου Στόχου για στόχο "Αύξηση 1kg".
     * TDEE = 2136 → 2136 + 1100 = 3236
     */
    @Test
    public void calculateDailyTarget_Gain1kg() {
        double weight = 80.0;
        double activityFactor = 1.2;

        User user = new User(NAME, "male", HEIGHT, weight, AGE, "gain_1kg", activityFactor);

        assertEquals("Ο στόχος για αύξηση 1kg είναι λανθασμένος.",
                3236, user.getTargetCalories());
    }
}
