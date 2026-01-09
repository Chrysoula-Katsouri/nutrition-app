package gr.softeng.team31;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import gr.softeng.team31.domain.User;
import gr.softeng.team31.util.DataPersistenceManager;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Η MainActivity λειτουργεί ως Router/Launcher
        checkUserAndNavigate();
        finish(); // Κλείνουμε την MainActivity ώστε να μην μπορεί ο χρήστης να επιστρέψει σε αυτήν
    }

    private void checkUserAndNavigate() {
        // Φόρτωση χρήστη (R.4.2)
        User currentUser = DataPersistenceManager.loadUser(this);

        if (currentUser == null) {
            // Αν δεν υπάρχει χρήστης, πηγαίνουμε στο ProfileActivity για δημιουργία
            Intent intent = new Intent(this, ProfileActivity.class);
            startActivity(intent);
        } else {
            // Αν υπάρχει χρήστης, πηγαίνουμε απευθείας στο ReportActivity (το κεντρικό dashboard, R.4.4)
            Intent intent = new Intent(this, ReportActivity.class);
            startActivity(intent);
        }
    }
}