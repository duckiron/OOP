package Model;

// Import all tracker classes
import Tracker.*;
// Import UI classes
import UI.InputManager;
import UI.MenuSystem;

public class RecordManager {

    // Main flow for adding a record (Called from HealthTracker)
    public static void addRecordFlow(DailyRecord dr, String date) {

        // 1. Show the menu
        MenuSystem.displayRecordMenu();

        // 2. Get user selection
        int type = InputManager.getMenuNumber("Select: ");

        // 3. Create the specific record object based on selection
        HealthRecord newRecord = createRecord(type, date);

        // If selection was invalid, stop here
        if (newRecord == null) {
            return;
        }

        // 4. Check if a record of this type already exists
        HealthRecord existing = dr.findRecordByType(newRecord.getClass());

        // 5. Save or Overwrite logic
        addOrUpdateRecord(dr, existing, newRecord);
    }

    // Helper method to save or overwrite data
    public static void addOrUpdateRecord(DailyRecord dr, HealthRecord existing, HealthRecord newRecord) {

        // If existing record is found
        if (existing != null) {
            // Ask user for confirmation
            boolean overwrite = InputManager.confirmOverwrite();

            if (!overwrite) {
                System.out.println("Canceled. Old record kept.");
                return;
            }

            // Remove the old one
            dr.removeRecord(existing);
        }

        // Add the new one
        dr.addRecord(newRecord);
        System.out.println("Record has been saved.");
    }

    // Factory method to create specific objects (Student Style Switch)
    public static HealthRecord createRecord(int type, String date) {

        switch (type) {
            case 1:
                int steps = InputManager.getInt("How many steps: ");
                return new StepTracker(date, steps);

            case 2:
                int cal = InputManager.getInt("Calories (kcal): ");
                return new CaloriesTracker(date, cal);

            case 3:
                double sleep = InputManager.getDouble("Sleep Hours: ");
                return new SleepTracker(date, sleep);

            case 4:
                int screen = InputManager.getInt("Screen Time (min): ");
                return new ScreenTimeTracker(date, screen);

            case 5:
                double weight = InputManager.getDouble("Weight (kg): ");
                return new WeightTracker(date, weight);

            case 6:
                int sys = InputManager.getInt("Systolic (SYS): ");
                int dia = InputManager.getInt("Diastolic (DIA): ");
                return new BloodPressureTracker(date, sys, dia);

            case 7:
                int moodLv = InputManager.getInt("Mood level (1~5): ");
                String moodType = InputManager.getString("Mood type (Happy / Sad / ...): ");
                return new MoodTracker(date, moodLv, moodType);

            case 8:
                int water = InputManager.getInt("Water intake (ml): ");
                return new WaterIntakeTracker(date, water);

            default:
                System.out.println("Invalid selection.");
                return null;
        }
    }
}