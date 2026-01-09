package gr.softeng.team31.domain;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
/**
 * Σκοπός: Παρέχει υπηρεσίες υπολογισμού και ανάλυσης δεδομένων.
 * Υπολογίζει το θερμιδικό ισοζύγιο και παράγει συγκεντρωτικές εβδομαδιαίες
 * αναφορές για την πρόοδο του χρήστη.
 */

public class ReportService {

    // Μορφή ημερομηνίας: yyyy-MM-dd
    private final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Υπολογίζει το συνολικό θερμιδικό ισοζύγιο.
     */
    public int calculateCaloricBalance(
            User user,
            List<Meal> meals,
            List<ActivityLog> activities) {

        int totalIntake = 0;
        int totalBurned = 0;

        if (meals != null) {
            for (Meal meal : meals) {
                totalIntake += meal.getTotalCalories();
            }
        }

        if (activities != null) {
            for (ActivityLog log : activities) {
                totalBurned += log.getBurnedCalories();
            }
        }

        return totalIntake - totalBurned;
    }

    /**
     * Παράγει εβδομαδιαία αναφορά για τις τελευταίες {@code days} ημέρες.
     */
    public String generateWeeklyReport(User user, int days) {

        if (user == null) {
            return "Δεν υπάρχει χρήστης για να δημιουργηθεί αναφορά.";
        }

        // 1. Ημερομηνίες περιόδου
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(days);

        // 2. Ανάκτηση δεδομένων χρήστη
        List<Meal> allMeals = user.getMeals();
        List<ActivityLog> allActivities = user.getActivityLogs();

        // 3. Φιλτράρισμα βάσει ημερομηνίας
        List<Meal> filteredMeals = filterMealsByDate(allMeals, startDate);
        List<ActivityLog> filteredActivities =
                filterActivitiesByDate(allActivities, startDate);

        // 4. Υπολογισμοί
        int balance =
                calculateCaloricBalance(user, filteredMeals, filteredActivities);

        int targetTotal = user.getTargetCalories() * days;

        int actualIntake = filteredMeals.stream()
                .mapToInt(Meal::getTotalCalories)
                .sum();

        int actualBurned = filteredActivities.stream()
                .mapToInt(ActivityLog::getBurnedCalories)
                .sum();

        // ✔ ΣΩΣΤΗ απόκλιση: με βάση το ΙΣΟΖΥΓΙΟ
        int deviationFromTarget = balance - targetTotal;

        // 5. Δημιουργία αναφοράς
        String result = "--- Εβδομαδιαία Αναφορά ---\n";
        result += String.format(
                "Περίοδος: %s έως %s\n",
                startDate.format(DATE_FORMATTER),
                endDate.format(DATE_FORMATTER)
        );

        result += "----------------------------------\n";
        result += "Συνολική Πρόσληψη: " + actualIntake + " kcal\n";
        result += "Συνολική Καύση: " + actualBurned + " kcal\n";
        result += "----------------------------------\n";
        result += "Συνολικός Στόχος Θερμίδων (" + days + " ημέρες): "
                + targetTotal + " kcal\n";
        result += "Πραγματικό Ισοζύγιο Θερμίδων: "
                + balance + " kcal\n";
        result += "Απόκλιση από τον Στόχο: "
                + deviationFromTarget + " kcal. ";

        // 6. Ανάλυση απόκλισης
        if (deviationFromTarget > 0) {
            result += " (Υπερκατανάλωση)";
        } else if (deviationFromTarget < 0) {
            result += " (Υποκατανάλωση)";
        } else {
            result += " (Ακριβώς στον στόχο!)";
        }

        result += "\n\n*Σημείωση: Δεν συμπεριλήφθηκε ανάλυση βάρους.";

        return result;
    }

    // ---------- Helper Methods ----------

    private List<Meal> filterMealsByDate(
            List<Meal> allMeals,
            LocalDate startDate) {

        if (allMeals == null) {
            return List.of();
        }

        return allMeals.stream()
                .filter(meal -> {
                    try {
                        LocalDate mealDate =
                                LocalDate.parse(meal.getDate(), DATE_FORMATTER);
                        return !mealDate.isBefore(startDate);
                    } catch (Exception e) {
                        return false;
                    }
                })
                .collect(Collectors.toList());
    }

    private List<ActivityLog> filterActivitiesByDate(
            List<ActivityLog> allLogs,
            LocalDate startDate) {

        if (allLogs == null) {
            return List.of();
        }

        return allLogs.stream()
                .filter(log -> {
                    try {
                        LocalDate logDate =
                                LocalDate.parse(log.getDate(), DATE_FORMATTER);
                        return !logDate.isBefore(startDate);
                    } catch (Exception e) {
                        return false;
                    }
                })
                .collect(Collectors.toList());
    }
}
