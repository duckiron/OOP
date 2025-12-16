package com.group.healthtracker.mood;

import com.group.healthtracker.base.HealthRecord;

public class Mood extends HealthRecord {

    private int moodLevel;     // 1~5 (5 is best)
    private String moodType;   // Ex: "Happy", "Sad", "Stressed"

    public Mood(String date, int moodLevel, String moodType) {
        super(date);
        this.moodLevel = moodLevel;
        this.moodType = moodType;
    }

    public int getMoodLevel() { return this.moodLevel; }
    public String getMoodType() { return this.moodType; }

    @Override
    public String toString() {
        return super.toString() + " | Mood: " + this.moodType + " (Level: " + this.moodLevel + "/5)";
    }

    @Override
    public void display() {
        System.out.println(this.toString());
    }
}