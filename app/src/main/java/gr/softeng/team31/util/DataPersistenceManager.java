package gr.softeng.team31.util;

import android.content.Context;
import gr.softeng.team31.domain.User;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class DataPersistenceManager {

    // Όνομα αρχείου για την αποθήκευση του User
    private static final String FILENAME = "user_profile.dat";

    /**
     * Αποθηκεύει το αντικείμενο User στον εσωτερικό χώρο αποθήκευσης (File I/O/Serialization).
     * @param context Το Context της εφαρμογής.
     * @param user Το αντικείμενο User για αποθήκευση.
     * @return true αν η αποθήκευση ήταν επιτυχής.
     */
    public static boolean saveUser(Context context, User user) {
        // Χρησιμοποιούμε try-with-resources για αυτόματο κλείσιμο των streams
        try (FileOutputStream fos = context.openFileOutput(FILENAME, Context.MODE_PRIVATE);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            // Γράφουμε ολόκληρο το αντικείμενο στο αρχείο
            oos.writeObject(user);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Φορτώνει το αντικείμενο User από τον εσωτερικό χώρο αποθήκευσης.
     * @param context Το Context της εφαρμογής.
     * @return Το φορτωμένο αντικείμενο User ή null αν αποτύχει.
     */
    public static User loadUser(Context context) {
        File file = context.getFileStreamPath(FILENAME);
        if (!file.exists()) {
            return null; // Δεν υπάρχει αρχείο χρήστη
        }

        try (FileInputStream fis = context.openFileInput(FILENAME);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            // Διαβάζουμε το αντικείμενο από το αρχείο
            return (User) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            // Σε περίπτωση σφάλματος (π.χ. NotSerializableException ή κατεστραμμένο αρχείο),
            // διαγράφουμε το αρχείο και επιστρέφουμε null.
            context.deleteFile(FILENAME);
            return null;
        }
    }
}