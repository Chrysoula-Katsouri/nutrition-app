package gr.softeng.team31;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import gr.softeng.team31.domain.Activity;
import gr.softeng.team31.domain.ActivityLog;
import gr.softeng.team31.domain.User;
import gr.softeng.team31.util.DataPersistenceManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ActivityLogActivity extends AppCompatActivity {

    private EditText etActivityName;
    private EditText etCaloriesPerHour; // Νέο πεδίο: Χρειάζεται για να φτιάξουμε το Activity object
    private EditText etDurationHours;   // Νέο πεδίο: Χρειάζεται για τον constructor του ActivityLog

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // ΠΡΟΣΟΧΗ: Το XML πρέπει να υπάρχει! (Διορθώνει Cannot resolve symbol 'activity_activity_log')
        setContentView(R.layout.activity_activity_log);

        // Σύνδεση Widgets
        etActivityName = findViewById(R.id.et_activity_name); // Διορθώνει Cannot resolve symbol 'et_activity_name'

        // ΝΕΑ ΣΥΝΔΕΣΗ WIDGETS
        etCaloriesPerHour = findViewById(R.id.et_calories_per_hour); // ΠΡΕΠΕΙ ΝΑ ΥΠΑΡΧΕΙ ΣΤΟ XML
        etDurationHours = findViewById(R.id.et_duration_hours);       // ΠΡΕΠΕΙ ΝΑ ΥΠΑΡΧΕΙ ΣΤΟ XML

        final Button btnSaveActivity = findViewById(R.id.btn_save_activity); // Διορθώνει Cannot resolve symbol 'btn_save_activity'

        btnSaveActivity.setOnClickListener(v -> logActivity());
    }

    // Η μέθοδος logActivity τώρα δεν δέχεται ορίσματα, αλλά χρησιμοποιεί τα πεδία της κλάσης (etActivityName, κλπ.)
    private void logActivity() {
        User currentUser = DataPersistenceManager.loadUser(this);

        if (currentUser == null) {
            Toast.makeText(this, "Σφάλμα: Δεν βρέθηκε ενεργό προφίλ.", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            // 1. Λήψη δεδομένων
            String activityName = etActivityName.getText().toString().trim();
            double caloriesPerHour = Double.parseDouble(etCaloriesPerHour.getText().toString());
            double durationHours = Double.parseDouble(etDurationHours.getText().toString());

            // 2. ΤΡΙΤΟ ΟΡΙΣΜΑ: Δημιουργία ημερομηνίας (date) σε String μορφή
            String todayDateString = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());

            // 3. Δημιουργία αντικειμένων Domain Model (R.3)

            // Α. Δημιουργία Activity (Η εξάρτηση, με 2 ορίσματα)
            Activity activityTemplate = new Activity(activityName, caloriesPerHour);

            // Β. Δημιουργία ActivityLog (ΠΕΡΝΑΜΕ ΤΑ 3 ΟΡΙΣΜΑΤΑ: Activity, durationHours, date)
            ActivityLog newLog = new ActivityLog(activityTemplate, durationHours, todayDateString);

            // 4. Προσθήκη δραστηριότητας στον χρήστη (Διορθώνει Cannot resolve method 'addActivity' in 'User')
            currentUser.logActivity(newLog);

            if (DataPersistenceManager.saveUser(this, currentUser)) {
                Toast.makeText(this, "Καταγράφηκε: " + newLog.getBurnedCalories() + " θερμίδες κάηκαν.", Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(this, "Αποτυχία αποθήκευσης δεδομένων.", Toast.LENGTH_LONG).show();
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Παρακαλώ εισάγετε έγκυρες αριθμητικές τιμές (Θερμίδες/Ώρα, Διάρκεια).", Toast.LENGTH_LONG).show();
        } catch (IllegalArgumentException e) {
            Toast.makeText(this, "Σφάλμα: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}