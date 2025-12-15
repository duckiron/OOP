package Main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// [Fixed Imports] Matches the folder names exactly
import Model.DailyRecord;
import Model.RecordManager;
import UI.InputManager;
import UI.MenuSystem;

public class HealthTracker {

    // Map to store daily records. Key is the date string.
    static Map<String, DailyRecord> recordMap = new HashMap<>();

    public static void main(String[] args) {

        // Infinite loop to keep the program running
        while (true) {
            
            // Display main menu using MenuSystem
            MenuSystem.displayMainMenu();

            // Get menu input safely
            int menu = InputManager.getMenuNumber("Select Menu: ");

            // Traditional switch statement (Student Style)
            switch (menu) {
                case 1:
                    handleRecordMenu();
                    break;
                case 2:
                    handleOutputMenu();
                    break;
                case 3:
                    System.out.println("Exiting program.");
                    return; // Terminate
                default:
                    System.out.println("Invalid selection. Please try again.");
                    break;
            }
        }
    }

    // Method to handle data entry
    public static void handleRecordMenu() {
        
        String date = InputManager.getDate("Input date (ex: 2025-12-02): ");

        DailyRecord dr = null;

        // Check if a record already exists
        if (recordMap.containsKey(date)) {
            dr = recordMap.get(date);
        } else {
            dr = new DailyRecord(date);
            recordMap.put(date, dr);
        }

        // Proceed to recording flow
        RecordManager.addRecordFlow(dr, date);
    }

    // Method to display all records
    public static void handleOutputMenu() {
        
        if (recordMap.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        // Sort keys
        List<String> keyList = new ArrayList<>();
        for (String key : recordMap.keySet()) {
            keyList.add(key);
        }
        Collections.sort(keyList);

        // Display each record
        for (int i = 0; i < keyList.size(); i++) {
            String date = keyList.get(i);
            DailyRecord record = recordMap.get(date);

            System.out.println("\n==== " + date + " Records ====");
            record.displayAll();
        }
    }
}