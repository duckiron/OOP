package Model;

import java.util.ArrayList;
import java.util.List;

// Import all tracker classes from Tracker package
import Tracker.*; 

public class DailyRecord {

    private String date;
    // List to store various health records (Polymorphism)
    private List<HealthRecord> records = new ArrayList<>();

    // Constructor
    public DailyRecord(String date) {
        this.date = date;
    }

    public String getDate() {
        return date;
    }

    // Method to add a new record to the list
    public void addRecord(HealthRecord r) {
        records.add(r);
    }

    // Feature: Find an existing record by its class type
    public HealthRecord findRecordByType(Class<?> type) {
        for (int i = 0; i < records.size(); i++) {
            HealthRecord r = records.get(i);
            // Check if the record is an instance of the requested type
            if (type.isInstance(r)) {
                return r; 
            }
        }
        return null; 
    }

    // Method to remove a specific record
    public void removeRecord(HealthRecord r) {
        records.remove(r);
    }

    // Method to display all records for this date
    public void displayAll() {
        // Display headers (Optional, depending on Main implementation)
        System.out.println("==== " + date + " Records ====");

        // Iterate through records and display each one
        for (HealthRecord r : records) {
            r.display(); // Dynamic binding
        }

        System.out.println("===================================");
    }
}