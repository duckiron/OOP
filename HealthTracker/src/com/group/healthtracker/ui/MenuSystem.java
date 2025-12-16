package com.group.healthtracker.ui;

import java.util.Scanner;

import com.group.healthtracker.step.StepManager;
import com.group.healthtracker.weight.WeightManager;
import com.group.healthtracker.sleep.SleepManager;
import com.group.healthtracker.waterintake.WaterIntakeManager;
import com.group.healthtracker.bloodpressure.BloodPressureManager;
import com.group.healthtracker.calories.CaloriesManager;
import com.group.healthtracker.mood.MoodManager;
import com.group.healthtracker.screentime.ScreenTimeManager;

public class MenuSystem {

    private StepManager stepMgr;
    private WeightManager weightMgr;
    private SleepManager sleepMgr;
    private WaterIntakeManager waterMgr;
    private BloodPressureManager bpMgr;
    private CaloriesManager calMgr;
    private MoodManager moodMgr;
    private ScreenTimeManager stMgr;
    
    private Scanner scanner;

    public MenuSystem() {
        this.stepMgr = new StepManager();
        this.weightMgr = new WeightManager();
        this.sleepMgr = new SleepManager();
        this.waterMgr = new WaterIntakeManager();
        this.bpMgr = new BloodPressureManager();
        this.calMgr = new CaloriesManager();
        this.moodMgr = new MoodManager();
        this.stMgr = new ScreenTimeManager();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;
        System.out.println("==========================================");
        System.out.println("   SMART HEALTH TRACKER SYSTEM");
        System.out.println("==========================================");

        while (running) {
            printMenu();
            String input = scanner.nextLine().trim();
            
            String date = "";
            if (input.matches("[1-8]")) {
                System.out.print("Enter Date (YYYY-MM-DD): ");
                // Convert input date to standard format
                String rawDate = scanner.nextLine().trim();
                date = formatDate(rawDate); 
            }

            try {
                switch (input) {
                    case "1": handleSteps(date); break;
                    case "2": handleWeight(date); break;
                    case "3": handleSleep(date); break;
                    case "4": handleWater(date); break;
                    case "5": handleBP(date); break;
                    case "6": handleCalories(date); break;
                    case "7": handleMood(date); break;
                    case "8": handleScreenTime(date); break;
                    case "9": generateFullReport(); break;
                    case "0": 
                        System.out.println("Goodbye! Stay Healthy!");
                        running = false; 
                        break;
                    default: System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: Invalid input format.");
            }
        }
    }

    // Helper method to format date string
    // Handles spaces (e.g., "2025 12 02" -> "2025-12-02")
    private String formatDate(String raw) {
        if (raw == null || raw.length() == 0) return "";
        
        // 1. Replace spaces with hyphens
        String formatted = raw.replace(" ", "-");
        
        // 2. Pad zeros if necessary
        String[] parts = formatted.split("-");
        if (parts.length == 3) {
            String y = parts[0];
            String m = (parts[1].length() == 1) ? "0" + parts[1] : parts[1];
            String d = (parts[2].length() == 1) ? "0" + parts[2] : parts[2];
            return y + "-" + m + "-" + d;
        }
        return formatted;
    }

    // ========================================================
    // Handler Methods
    // ========================================================

    private void handleSteps(String date) {
        var old = stepMgr.getStepByDate(date);
        if (old != null) {
            if (!askOverwrite("Step", old.toString())) return;
            stepMgr.removeStep(old);
        }
        System.out.print("Enter Steps: ");
        stepMgr.addStep(date, Integer.parseInt(scanner.nextLine().trim()));
    }

    private void handleWeight(String date) {
        var old = weightMgr.getWeightByDate(date);
        if (old != null) {
            if (!askOverwrite("Weight", old.toString())) return;
            weightMgr.removeWeight(old);
        }
        System.out.print("Enter Weight (kg): ");
        weightMgr.addWeight(date, Double.parseDouble(scanner.nextLine().trim()));
    }

    private void handleSleep(String date) {
        var old = sleepMgr.getSleepByDate(date);
        if (old != null) {
            if (!askOverwrite("Sleep", old.toString())) return;
            sleepMgr.removeSleep(old);
        }
        System.out.print("Enter Sleep Hours: ");
        sleepMgr.addSleep(date, Double.parseDouble(scanner.nextLine().trim()));
    }

    private void handleWater(String date) {
        var old = waterMgr.getWaterIntakeByDate(date);
        if (old != null) {
            if (!askOverwrite("Water", old.toString())) return;
            waterMgr.removeWaterIntake(old);
        }
        System.out.print("Enter Water (ml): ");
        waterMgr.addWaterIntake(date, Integer.parseInt(scanner.nextLine().trim()));
    }

    private void handleBP(String date) {
        var old = bpMgr.getBloodPressureByDate(date);
        if (old != null) {
            if (!askOverwrite("BP", old.toString())) return;
            bpMgr.removeBloodPressure(old);
        }
        System.out.print("Enter Systolic (High): ");
        int sys = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter Diastolic (Low): ");
        int dia = Integer.parseInt(scanner.nextLine().trim());
        bpMgr.addBloodPressure(date, sys, dia);
    }

    private void handleCalories(String date) {
        var old = calMgr.getCaloriesByDate(date);
        if (old != null) {
            if (!askOverwrite("Calories", old.toString())) return;
            calMgr.removeCalories(old);
        }
        System.out.print("Enter Calories (kcal): ");
        calMgr.addCalories(date, Integer.parseInt(scanner.nextLine().trim()));
    }

    private void handleMood(String date) {
        var old = moodMgr.getMoodByDate(date);
        if (old != null) {
            if (!askOverwrite("Mood", old.toString())) return;
            moodMgr.removeMood(old);
        }
        System.out.print("Enter Mood Level (1-5): ");
        int level = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter Mood Type (Ex: HAPPY...): ");
        String type = scanner.nextLine().trim().toUpperCase();
        moodMgr.addMood(date, level, type);
    }

    private void handleScreenTime(String date) {
        var old = stMgr.getScreenTimeByDate(date);
        if (old != null) {
            if (!askOverwrite("Screen Time", old.toString())) return;
            stMgr.removeScreenTime(old);
        }
        System.out.print("Enter Screen Time (min): ");
        stMgr.addScreenTime(date, Integer.parseInt(scanner.nextLine().trim()));
    }

    private boolean askOverwrite(String type, String info) {
        System.out.println("(!) A " + type + " record exists: " + info);
        System.out.print(">> Overwrite? (Y/N): ");
        return scanner.nextLine().trim().equalsIgnoreCase("Y");
    }

    private void printMenu() {
        System.out.println("\n----------- MAIN MENU -----------");
        System.out.println("1. Steps");
        System.out.println("2. Weight");
        System.out.println("3. Sleep");
        System.out.println("4. Water");
        System.out.println("5. BP");
        System.out.println("6. Calories");
        System.out.println("7. Mood");
        System.out.println("8. Screen Time");
        System.out.println("9. Show Report");
        System.out.println("0. Exit");
        System.out.print(">> Choose: ");
    }

    private void generateFullReport() {
        System.out.println("\n=== COMPREHENSIVE REPORT ===");
        stepMgr.displayAllSteps();
        weightMgr.displayAllWeights();
        sleepMgr.displayAllSleeps();
        waterMgr.displayAll();
        bpMgr.displayAll();
        calMgr.displayAll();
        moodMgr.displayAllMoods();
        stMgr.displayAll();
        System.out.println("============================");
    }
}