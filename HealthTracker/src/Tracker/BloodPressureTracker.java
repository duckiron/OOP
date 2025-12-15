package Tracker;

import Model.HealthRecord;

public class BloodPressureTracker extends HealthRecord {

    // Fields for blood pressure readings
    private int systolic;   // SYS (Upper number)
    private int diastolic;  // DIA (Lower number)

    // Constructor: Initializes the date and pressure values
    public BloodPressureTracker(String date, int systolic, int diastolic) {
        super(date); // Pass date to the parent class (HealthRecord)
        this.systolic = systolic;
        this.diastolic = diastolic;
    }

    // Getters & Setters
    public int getSystolic() {
        return systolic;
    }

    public void setSystolic(int systolic) {
        this.systolic = systolic;
    }

    public int getDiastolic() {
        return diastolic;
    }

    public void setDiastolic(int diastolic) {
        this.diastolic = diastolic;
    }

    // Override toString() to return a formatted string representation
    @Override
    public String toString() {
        return "[Blood Pressure] "
                + ", SYS: " + systolic 
                + ", DIA: " + diastolic + " mmHg";
    }

    // Override display() to print the record using toString()
    // This supports polymorphism when called from DailyRecord
    @Override
    public void display() {
        System.out.println(toString());
    }
}