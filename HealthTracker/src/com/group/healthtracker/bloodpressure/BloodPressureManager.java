package com.group.healthtracker.bloodpressure;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BloodPressureManager {

    private List<BloodPressure> bpList;

    public BloodPressureManager() {
        this.bpList = new ArrayList<>();
    }

    // Find record by date
    public BloodPressure getBloodPressureByDate(String date) {
        for (BloodPressure bp : this.bpList) {
            if (bp.getDate().equals(date)) {
                return bp;
            }
        }
        return null;
    }

    // Remove existing record
    public void removeBloodPressure(BloodPressure bp) {
        if (this.bpList.contains(bp)) {
            this.bpList.remove(bp);
            System.out.println(">> Previous record removed.");
        }
    }

    public void addBloodPressure(String date, int sys, int dia) {
        BloodPressure newBP = new BloodPressure(date, sys, dia);
        this.bpList.add(newBP);
        System.out.println("Result: Blood pressure recorded.");
    }

    public void displayAll() {
        System.out.println("\n==== Blood Pressure Records ====");
        
        // Sort by date
        if (!this.bpList.isEmpty()) {
            Collections.sort(this.bpList);
        }

        if (this.bpList.isEmpty()) {
            System.out.println("No records found.");
        } else {
            for (BloodPressure bp : this.bpList) {
                bp.display();
            }
        }
    }
}