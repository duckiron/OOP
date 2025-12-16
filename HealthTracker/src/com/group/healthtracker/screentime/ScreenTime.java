package com.group.healthtracker.screentime;

import com.group.healthtracker.base.HealthRecord;

public class ScreenTime extends HealthRecord {

    private int minutes; // Using Hour(Minute)

    public ScreenTime(String date, int minutes) {
        super(date);
        this.minutes = minutes;
    }

    public int getMinutes() { return this.minutes; }

    @Override
    public String toString() {
        return super.toString() + " | Screen Time: " + this.minutes + " min";
    }

    @Override
    public void display() {
        System.out.println(this.toString());
    }
}