package gr.softeng.team31;

import gr.softeng.team31.domain.*;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ReportServiceTest {

    private final ReportService reportService = new ReportService();

    /**
     * Ελέγχει τον υπολογισμό του ισοζυγίου.
     */
    @Test
    public void calculateCaloricBalance_CorrectCalculation() {

        // Intake
        Food food = new Food("Φαγητό", 200, "Γενική");

        Meal meal1 = new Meal("Πρωινό", "2025-12-05");
        meal1.addFood(food, 150); // 300 kcal

        Meal meal2 = new Meal("Σνακ", "2025-12-05");
        meal2.addFood(food, 25);  // 50 kcal

        List<Meal> meals = List.of(meal1, meal2); // 350 kcal total

        // Burned
        Activity activity = new Activity("Άσκηση", 600.0);

        ActivityLog act1 = new ActivityLog(activity, 0.25, "2025-12-05"); // 150 kcal
        ActivityLog act2 = new ActivityLog(activity, 0.1, "2025-12-05");  // 60 kcal

        List<ActivityLog> activities = List.of(act1, act2); // 210 kcal total

        int balance = reportService.calculateCaloricBalance(null, meals, activities);

        assertEquals("Ο υπολογισμός του ισοζυγίου είναι λανθασμένος.",
                140, balance);
    }

    /**
     * Ελέγχει την εβδομαδιαία αναφορά για υπερκατανάλωση.
     */
    @Test
    public void generateWeeklyReport_PositiveDeviation() {

        final int targetPerDay = 2000;
        final int days = 7;
        final int actualBalance = 14500;  // 500 πάνω από τον στόχο
        final int expectedDeviation = 500;

        // User mock — ΧΩΡΙΣ extra κλάσεις!
        User fakeUser = new User("Test", "male", 180, 80.0, 30, "maintenance", 1.0) {
            @Override public int getTargetCalories() { return targetPerDay; }
            @Override public List<Meal> getMeals() { return new ArrayList<>(); }
            @Override public List<ActivityLog> getActivityLogs() { return new ArrayList<>(); }
        };

        // ReportService mock — ΧΩΡΙΣ extra κλάσεις!
        ReportService fakeReportService = new ReportService() {
            @Override
            public int calculateCaloricBalance(User u, List<Meal> m, List<ActivityLog> a) {
                return actualBalance;
            }
        };

        String report = fakeReportService.generateWeeklyReport(fakeUser, days);

        assertTrue("Η αναφορά πρέπει να δείχνει υπερκατανάλωση.",
                report.contains("(Υπερκατανάλωση)"));

        assertTrue("Η αναφορά πρέπει να έχει τη σωστή απόκλιση.",
                report.contains("Απόκλιση από τον Στόχο: " + expectedDeviation));
    }
}

