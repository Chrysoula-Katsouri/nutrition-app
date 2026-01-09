package gr.softeng.team31;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import gr.softeng.team31.domain.User;
import gr.softeng.team31.domain.WeightLog; // Ακόμα χρειάζεται για την εμφάνιση του ιστορικού
import gr.softeng.team31.util.DataPersistenceManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.List;

public class WeightLogActivity extends AppCompatActivity {

    private TextView tvLastWeight;
    private EditText etNewWeight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Χρειάζεται το activity_weight_log.xml
        setContentView(R.layout.activity_weight_log);

        // Σύνδεση Widgets
        tvLastWeight = findViewById(R.id.tv_last_weight);
        etNewWeight = findViewById(R.id.et_new_weight);
        final Button btnSaveWeight = findViewById(R.id.btn_save_weight);

        displayLastWeight();

        btnSaveWeight.setOnClickListener(v -> logWeight());
    }

    // Εμφανίζει την τελευταία καταγραφή βάρους
    private void displayLastWeight() {
        User currentUser = DataPersistenceManager.loadUser(this);
        if (currentUser != null) {
            // Χρησιμοποιούμε τη μέθοδο getWeightHistory() που υπάρχει στην User.java
            List<WeightLog> history = currentUser.getWeightHistory();
            if (history != null && !history.isEmpty()) {
                WeightLog lastLog = history.get(history.size() - 1);
                tvLastWeight.setText("Τελευταία καταγραφή: " + lastLog.getWeight() + " kg (" + lastLog.getDate() + ")");
            } else {
                tvLastWeight.setText("Τελευταία καταγραφή: Καμία.");
            }
        }
    }

    // Μέθοδος καταγραφής βάρους
    private void logWeight() {
        User currentUser = DataPersistenceManager.loadUser(this);

        if (currentUser == null) {
            Toast.makeText(this, "Σφάλμα: Δεν βρέθηκε ενεργό προφίλ.", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            double newWeight = Double.parseDouble(etNewWeight.getText().toString());

            // 1. Δημιουργία του String ημερομηνίας
            String todayDateString = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());

            // 2. ΚΛΗΣΗ ΤΗΣ ΜΕΘΟΔΟΥ ΤΗΣ USER.JAVA: logWeight(double newWeight, String date)
            currentUser.logWeight(newWeight, todayDateString);
            // Αυτό διορθώνει το σφάλμα: Cannot resolve method 'addWeight' in 'User'

            // 3. Αποθήκευση
            if (DataPersistenceManager.saveUser(this, currentUser)) {
                Toast.makeText(this, "Το νέο βάρος " + newWeight + " kg αποθηκεύτηκε.", Toast.LENGTH_LONG).show();
                displayLastWeight(); // Ενημέρωση του UI
            } else {
                Toast.makeText(this, "Αποτυχία αποθήκευσης δεδομένων.", Toast.LENGTH_LONG).show();
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Παρακαλώ εισάγετε έγκυρη αριθμητική τιμή βάρους.", Toast.LENGTH_LONG).show();
        } catch (IllegalArgumentException e) {
            Toast.makeText(this, "Σφάλμα: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        displayLastWeight();
    }
}