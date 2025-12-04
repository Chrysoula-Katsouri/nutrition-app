package gr.softeng.team31;

import gr.softeng.team31.domain.Food;
import gr.softeng.team31.domain.Meal;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

/**
 * JUnit Tests για την κλάση Meal.
 * Ελέγχει την προσθήκη τροφίμων και τον υπολογισμό συνολικών θερμίδων.
 */
public class MealTest {

    /**
     * Ελέγχει τον υπολογισμό συνολικών θερμίδων για ένα γεύμα με πολλαπλά συστατικά.
     * Συστατικό 1 (Κοτόπουλο): 150 θερμίδες / 100g. Ποσότητα: 200g. → 300 θερμίδες.
     * Συστατικό 2 (Ρύζι): 350 θερμίδες / 100g. Ποσότητα: 50g. → 175 θερμίδες.
     * Σύνολο: 300 + 175 = 475 θερμίδες.
     */
    @Test
    public void calculateTotalCalories_MultipleFoods() {
        // Δημιουργία τροφών
        Food chicken = new Food("Κοτόπουλο", 150, "Πρωτεΐνη");
        Food rice = new  Food("Ρύζι", 350, "Υδατάνθρακας");

        // Δημιουργία Γεύματος
        Meal lunch = new Meal("Μεσημεριανό", "2025-12-04");

        // Προσθήκη συστατικών (logFood)
        lunch.addFood(chicken, 200); // 300 kcal
        lunch.addFood(rice, 50); // 175 kcal

        // Έλεγχος
        assertEquals("Ο συνολικός υπολογισμός θερμίδων γεύματος είναι λανθασμένος.",
                475, lunch.getTotalCalories());
    }

    /**
     * Ελέγχει την προσθήκη ενός συστατικού.
     */
    @Test
    public void calculateTotalCalories_SingleFood() {
        Food apple = new Food("Μήλο", 52, "Φρούτο");
        Meal snack = new Meal("Σνακ", "2025-12-04");

        snack.addFood(apple, 100); // 52 kcal

        assertEquals("Ο υπολογισμός για μοναδικό τρόφιμο είναι λανθασμένος.",
                52, snack.getTotalCalories());
    }
}
