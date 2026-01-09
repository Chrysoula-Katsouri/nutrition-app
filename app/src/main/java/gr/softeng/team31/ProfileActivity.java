package gr.softeng.team31;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import gr.softeng.team31.domain.User;
import gr.softeng.team31.util.DataPersistenceManager;
// Χρειάζεται το ReportActivity για την πλοήγηση μετά την επιτυχή αποθήκευση
import gr.softeng.team31.ReportActivity;

public class ProfileActivity extends AppCompatActivity {

    // Πίνακας για την αντιστοίχιση των Strings του Activity Factor με τις αριθμητικές τους τιμές.
    // Αυτό πρέπει να αντιστοιχεί στη σειρά των στοιχείων στο strings.xml.
    private static final double[] ACTIVITY_FACTORS = {1.2, 1.375, 1.55, 1.725, 1.9};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Σύνδεση της Activity με το XML layout: res/layout/activity_profile
        setContentView(R.layout.activity_profile);

        // 1. Πρόσβαση στα αντικείμενα της διεπαφής χρήστη (Widgets) με findViewById()
        // Αυτή είναι η τυπική διαδικασία που περιγράφεται στις διαφάνειες
        final EditText etName = findViewById(R.id.et_name);
        final EditText etHeight = findViewById(R.id.et_height);
        final EditText etWeight = findViewById(R.id.et_weight);
        final EditText etAge = findViewById(R.id.et_age);
        final Spinner spGender = findViewById(R.id.sp_gender);
        final Spinner spGoal = findViewById(R.id.sp_goal);
        final Spinner spActivityFactor = findViewById(R.id.sp_activity_factor);

        final Button btnSaveProfile = findViewById(R.id.btn_save_profile);

        // 2. Ανάθεση χειριστή γεγονότων (click listener) στο κουμπί
        btnSaveProfile.setOnClickListener(v -> saveProfile(etName, etHeight, etWeight, etAge, spGender, spGoal, spActivityFactor));
    }

    private void saveProfile(EditText etName, EditText etHeight, EditText etWeight, EditText etAge,
                             Spinner spGender, Spinner spGoal, Spinner spActivityFactor) {
        try {
            // Λήψη δεδομένων από τα πεδία
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("Το όνομα είναι υποχρεωτικό.");
            }

            // Λήψη επιλογών από τα Spinners
            String gender = spGender.getSelectedItem().toString().toLowerCase();
            String goal = spGoal.getSelectedItem().toString();

            // Μετατροπή των String σε αριθμητικούς τύπους (ελέγχεται για κενά/λάθη)
            int height = Integer.parseInt(etHeight.getText().toString());
            double weight = Double.parseDouble(etWeight.getText().toString());
            int age = Integer.parseInt(etAge.getText().toString());

            // Λήψη αριθμητικής τιμής για το Activity Factor
            int factorIndex = spActivityFactor.getSelectedItemPosition();
            double activityFactor = ACTIVITY_FACTORS[factorIndex];

            // Δημιουργία αντικειμένου User (καλεί τη λογική R.3 για υπολογισμό στόχου)
            User newUser = new User(name, gender, height, weight, age, goal, activityFactor);

            // Αποθήκευση του αντικειμένου User
            if (DataPersistenceManager.saveUser(this, newUser)) {
                // Εμφάνιση μηνύματος επιτυχίας με το αποτέλεσμα του R.3
                Toast.makeText(this, "Το προφίλ αποθηκεύτηκε. Στόχος: " + newUser.getTargetCalories() + " kcal.", Toast.LENGTH_LONG).show();

                // Πλοήγηση στο ReportActivity (Dashboard)
                Intent intent = new Intent(this, ReportActivity.class);
                startActivity(intent);
                finish(); // Κλείνει την τρέχουσα Activity
            } else {
                Toast.makeText(this, "Σφάλμα κατά την αποθήκευση του προφίλ.", Toast.LENGTH_LONG).show();
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Παρακαλώ συμπληρώστε όλα τα αριθμητικά πεδία με έγκυρες τιμές.", Toast.LENGTH_LONG).show();
        } catch (IllegalArgumentException e) {
            Toast.makeText(this, "Σφάλμα: " + e.getMessage(), Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            // Αυτό πιάνει και το NotSerializableException αν το Domain Model δεν έχει implements Serializable
            Toast.makeText(this, "Απρόσμενο Σφάλμα κατά τη δημιουργία χρήστη.", Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }
}
