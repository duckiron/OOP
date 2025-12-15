package Tracker;

import Model.HealthRecord;

public class MoodTracker extends HealthRecord {

    private int moodLevel;     // Range: 1 ~ 5
    private String moodType;   // e.g., "Happy", "Sad", "Stressed"

    // Constructor: Initializes date, mood level, and mood type
    public MoodTracker(String date, int moodLevel, String moodType) {
        super(date);
        this.moodLevel = moodLevel;
        this.moodType = moodType;
    }

    // Getters & Setters
    public int getMoodLevel() {
        return moodLevel;
    }

    public void setMoodLevel(int moodLevel) {
        this.moodLevel = moodLevel;
    }

    public String getMoodType() {
        return moodType;
    }

    public void setMoodType(String moodType) {
        this.moodType = moodType;
    }

    // Override toString() to return a formatted string representation
    @Override
    public String toString() {
        return "[Mood] "
                + ", Level: " + moodLevel
                + ", Type: " + moodType;
    }

    // Override display() to print the record using toString()
    @Override
    public void display() {
        System.out.println(toString());
    }
}