package gr.softeng.team31.domain;

import java.util.List;

public class ReportService {

    /** Υπολογίζει το συνολικό θερμιδικό ισοζύγιο για μια περίοδο (π.χ. 7 ημέρες). */
    public int calculateCaloricBalance(User user, List<Meal> meals, List<ActivityLog> activities) {
        int totalIntake = 0;
        int totalBurned = 0;

        // Άθροισμα κατανάλωσης
        for (Meal meal : meals) {
            totalIntake += meal.getTotalCalories();
        }

        // Άθροισμα καύσεων
        for (ActivityLog log : activities) {
            totalBurned += log.getBurnedCalories();
        }

        // Υπολογισμός ισοζυγίου: Κατανάλωση - Καύσεις
        return totalIntake - totalBurned;
    }

    /** Παράγει εβδομαδιαία στατιστικά (απλοποιημένο παράδειγμα). */
    public String generateWeeklyReport(User user, int days) {
        // Υποθέτουμε ότι η λογική του πεδίου (Repositories) έχει φέρει τα σωστά δεδομένα
        List<Meal> weekMeals = user.getMeals(); // Χρειάζεται φιλτράρισμα με ημερομηνία
        List<ActivityLog> weekActivities = user.getActivityLogs(); // Χρειάζεται φιλτράρισμα με ημερομηνία

        int balance = calculateCaloricBalance(user, weekMeals, weekActivities);
        int targetTotal = user.getTargetCalories() * days;
        int deviation = balance - targetTotal;

        String result = "--- Εβδομαδιαία Αναφορά ---\n";
        result += "Συνολικός Στόχος Θερμίδων (" + days + " ημέρες): " + targetTotal + "\n";
        result += "Πραγματικό Ισοζύγιο Θερμίδων: " + balance + "\n";
        result += "Απόκλιση από τον Στόχο: " + deviation + " θερμίδες. ";

        if (deviation > 0) {
            result += " (Υπερκατανάλωση)";
        } else if (deviation < 0) {
            result += " (Υποκατανάλωση)";
        } else {
            result += " (Ακριβώς στον στόχο!)";
        }

        // Χρειάζεται πρόσθετη λογική για τον έλεγχο βάρους

        return result;
    }
}