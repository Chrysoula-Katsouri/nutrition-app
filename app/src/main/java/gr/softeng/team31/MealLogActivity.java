package gr.softeng.team31;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import gr.softeng.team31.domain.Food;
import gr.softeng.team31.domain.Meal;
import gr.softeng.team31.domain.User;
import gr.softeng.team31.util.DataPersistenceManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MealLogActivity extends AppCompatActivity {

    // Δήλωση των πεδίων για χρήση σε όλη την κλάση
    private Spinner spMealType;
    private EditText etFoodName;
    private EditText etCalories;
    private EditText etQuantity;
    private Button btnSaveMeal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meal_log);

        // Σύνδεση Widgets
        spMealType = findViewById(R.id.sp_meal_type);
        etFoodName = findViewById(R.id.et_food_name);
        etCalories = findViewById(R.id.et_calories);
        etQuantity = findViewById(R.id.et_quantity);
        btnSaveMeal = findViewById(R.id.btn_save_meal);

        btnSaveMeal.setOnClickListener(v -> logMeal());
    }

    // Η μέθοδος logMeal τώρα χρησιμοποιεί τα πεδία της κλάσης
    private void logMeal() {
        User currentUser = DataPersistenceManager.loadUser(this);
        if (currentUser == null) {
            Toast.makeText(this, "Σφάλμα: Δεν βρέθηκε ενεργό προφίλ.", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            // 1. Λήψη δεδομένων
            String mealType = spMealType.getSelectedItem().toString();
            String foodName = etFoodName.getText().toString().trim();
            int caloriesPer100g = Integer.parseInt(etCalories.getText().toString());
            int quantityInGrams = Integer.parseInt(etQuantity.getText().toString());

            // Ημερομηνία για τους constructors Meal/WeightLog
            String todayDateString = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());

            // 2. Δημιουργία αντικειμένων Domain Model (R.3)

            // Α. Δημιουργία Food (Με 3 ορίσματα: name, caloriesPer100g, category)
            // Διορθώνει το σφάλμα: Expected 3 arguments but found 4
            Food newFood = new Food(foodName, caloriesPer100g, "General");

            // Β. Δημιουργία Meal (Με 2 ορίσματα: type, date)
            Meal newMeal = new Meal(mealType, todayDateString);

            // Γ. Προσθήκη Food στο Meal (Με 2 ορίσματα: food, quantityInGrams)
            newMeal.addFood(newFood, quantityInGrams);
            // Διορθώνει το σφάλμα: Cannot resolve method 'calculateTotalCalories'

            // 3. Προσθήκη στο χρήστη
            currentUser.logMeal(newMeal);

            if (DataPersistenceManager.saveUser(this, currentUser)) {
                Toast.makeText(this, "Καταγράφηκε: " + newMeal.getTotalCalories() + " θερμίδες.", Toast.LENGTH_LONG).show();
                finish();
            } else { Toast.makeText(this, "Αποτυχία αποθήκευσης δεδομένων.", Toast.LENGTH_LONG).show(); }

        } catch (NumberFormatException e) { Toast.makeText(this, "Παρακαλώ εισάγετε έγκυρες αριθμητικές τιμές.", Toast.LENGTH_LONG).show(); }
        catch (IllegalArgumentException e) { Toast.makeText(this, "Σφάλμα: " + e.getMessage(), Toast.LENGTH_LONG).show(); }
    }
}