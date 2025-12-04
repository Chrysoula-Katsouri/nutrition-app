package gr.softeng.team31;

import gr.softeng.team31.domain.Food;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class FoodTest {

    @Test
    public void calculateCalories_DoubleQuantity() {
        Food apple = new Food("Μήλο", 52, "Φρούτο");

        // 52 * 200g / 100g = 104
        assertEquals("Λανθασμένος υπολογισμός για διπλάσια ποσότητα.",
                104, apple.calculateCalories(200));
    }

    @Test
    public void calculateCalories_HalfQuantity() {
        Food rice = new Food("Ρύζι", 350, "Υδατάνθρακας");

        // 350 * 50g / 100g = 175
        assertEquals("Λανθασμένος υπολογισμός για μισή ποσότητα.",
                175, rice.calculateCalories(50));
    }

    @Test
    public void calculateCalories_RoundingNeeded() {
        Food chicken = new Food("Κοτόπουλο", 150, "Πρωτεΐνη");

        // 124.5 → 125
        assertEquals("Ο υπολογισμός δεν στρογγυλοποιήθηκε σωστά.",
                125, chicken.calculateCalories(83));
    }
}