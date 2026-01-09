package gr.softeng.team31;

import gr.softeng.team31.domain.*;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Σκοπός: Η κλάση ReportServiceTest περιλαμβάνει τους αυτόματους ελέγχους (Unit Tests)
 * για την επαλήθευση της επιχειρησιακής λογικής που αφορά την παραγωγή αναφορών
 * και τον υπολογισμό του θερμιδικού ισοζυγίου.
 */
public class ReportServiceTest {

    private final ReportService reportService = new ReportService();

    /**
     * Σκοπός: Έλεγχος της ορθότητας του υπολογισμού του θερμιδικού ισοζυγίου.
     * Η δοκιμασία επαληθεύει ότι η μέθοδος calculateCaloricBalance αφαιρεί σωστά
     * τις συνολικές θερμίδες που κάηκαν από τις συνολικές θερμίδες που καταναλώθηκαν.
     */
    @Test
    public void calculateCaloricBalance_CorrectCalculation() {

        // 1. Δεδομένα Πρόσληψης (Intake)
        Food food = new Food("Φαγητό", 200, "Γενική");

        Meal meal1 = new Meal("Πρωινό", "2025-12-05");
        meal1.addFood(food, 150); // Υπολογισμός: (200 * 150/100) = 300 kcal

        Meal meal2 = new Meal("Σνακ", "2025-12-05");
        meal2.addFood(food, 25);  // Υπολογισμός: (200 * 25/100) = 50 kcal

        List<Meal> meals = List.of(meal1, meal2); // Σύνολο: 350 kcal

        // 2. Δεδομένα Καύσης (Burned)
        Activity activity = new Activity("Άσκηση", 600.0);

        ActivityLog act1 = new ActivityLog(activity, 0.25, "2025-12-05"); // (600 * 0.25) = 150 kcal
        ActivityLog act2 = new ActivityLog(activity, 0.1, "2025-12-05");  // (600 * 0.1) = 60 kcal

        List<ActivityLog> activities = List.of(act1, act2); // Σύνολο: 210 kcal

        // 3. Εκτέλεση ελέγχου (350 - 210 = 140)
        int balance = reportService.calculateCaloricBalance(null, meals, activities);

        assertEquals(
                "Ο υπολογισμός του ισοζυγίου είναι λανθασμένος.",
                140,
                balance
        );
    }

    /**
     * Σκοπός: Έλεγχος της παραγωγής εβδομαδιαίας αναφοράς σε περίπτωση υπερκατανάλωσης.
     * Η δοκιμασία επαληθεύει ότι το σύστημα εντοπίζει σωστά τη θετική απόκλιση από τον
     * ημερήσιο στόχο και εμφανίζει την ένδειξη "(Υπερκατανάλωση)" καθώς και το σωστό
     * ποσό της απόκλισης στο κείμενο της αναφοράς.
     */
    @Test
    public void generateWeeklyReport_PositiveDeviation() {

        final int targetPerDay = 2000;
        final int days = 7;
        final int actualBalance = 14500; // 500 πάνω από τον στόχο (2000*7 = 14000)
        final int expectedDeviation = 500;

        // Δημιουργία Fake User για απομόνωση του ελέγχου (Stubbing)
        User fakeUser = new User("Test", "male", 180, 80.0, 30, "maintenance", 1.0) {
            @Override
            public int getTargetCalories() {
                return targetPerDay;
            }

            @Override
            public List<Meal> getMeals() {
                return new ArrayList<>();
            }

            @Override
            public List<ActivityLog> getActivityLogs() {
                return new ArrayList<>();
            }
        };

        // Δημιουργία Fake ReportService για τον έλεγχο αποκλειστικά της παραγωγής του String
        ReportService fakeReportService = new ReportService() {
            @Override
            public int calculateCaloricBalance(User u, List<Meal> m, List<ActivityLog> a) {
                return actualBalance;
            }
        };

        String report = fakeReportService.generateWeeklyReport(fakeUser, days);

        // Επαλήθευση περιεχομένου αναφοράς
        assertTrue(
                "Η αναφορά πρέπει να περιέχει την ένδειξη υπερκατανάλωσης.",
                report.contains(" (Υπερκατανάλωση)")
        );

        assertTrue(
                "Η αναφορά πρέπει να αναγράφει τη σωστή τιμή απόκλισης.",
                report.contains("Απόκλιση από τον Στόχο: " + expectedDeviation)
        );
    }
}