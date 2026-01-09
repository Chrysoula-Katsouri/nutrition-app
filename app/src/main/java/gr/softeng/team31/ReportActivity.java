package gr.softeng.team31;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import gr.softeng.team31.domain.ReportService;
import gr.softeng.team31.domain.User;
import gr.softeng.team31.util.DataPersistenceManager;

public class ReportActivity extends AppCompatActivity {

    private User currentUser;
    private ReportService reportService;
    private TextView tvTargetCalories;
    private TextView tvWeeklyReport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Σύνδεση με το activity_report.xml
        setContentView(R.layout.activity_report);

        reportService = new ReportService();

        // 1. Πρόσβαση στα widgets (Views)
        tvTargetCalories = findViewById(R.id.tv_target_calories);
        tvWeeklyReport = findViewById(R.id.tv_weekly_report);

        // 2. Ρύθμιση Listeners για πλοήγηση στα Activities Καταγραφής
        // ΠΡΟΣΟΧΗ: Οι κλάσεις MealLogActivity, ActivityLogActivity, WeightLogActivity
        // πρέπει να υπάρχουν για να κάνει compile αυτό.
        findViewById(R.id.btn_log_meal).setOnClickListener(v -> navigateTo(MealLogActivity.class));
        findViewById(R.id.btn_log_activity).setOnClickListener(v -> navigateTo(ActivityLogActivity.class));
        findViewById(R.id.btn_log_weight).setOnClickListener(v -> navigateTo(WeightLogActivity.class));
    }

    /**
     * Η onResume καλείται κάθε φορά που επιστρέφουμε στην οθόνη (π.χ. μετά από μια καταχώριση)
     * για να ενημερωθούν τα στατιστικά.
     */
    @Override
    protected void onResume() {
        super.onResume();
        loadDataAndGenerateReport();
    }

    private void loadDataAndGenerateReport() {
        // Φόρτωση χρήστη (λογική R.4.2)
        currentUser = DataPersistenceManager.loadUser(this);

        if (currentUser == null) {
            Toast.makeText(this, "Σφάλμα: Δεν βρέθηκε προφίλ χρήστη.", Toast.LENGTH_LONG).show();
            // Αν δεν βρεθεί χρήστης, επιστρέφουμε στην οθόνη προφίλ
            Intent intent = new Intent(this, ProfileActivity.class);
            startActivity(intent);
            finish();
            return;
        }

        // 3. Εμφάνιση βασικών πληροφοριών (Στόχος Θερμίδων από User.java R.3)
        tvTargetCalories.setText(currentUser.getTargetCalories() + " kcal");

        // 4. Δημιουργία και εμφάνιση αναφοράς (χρήση λογικής R.3: ReportService)
        String report = reportService.generateWeeklyReport(
                currentUser,
                7 // Ημέρες για την εβδομαδιαία αναφορά
        );
        tvWeeklyReport.setText(report);
    }

    private void navigateTo(Class<?> targetActivity) {
        Intent intent = new Intent(this, targetActivity);
        startActivity(intent);
    }
}
