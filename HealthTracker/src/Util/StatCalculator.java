package Util;

import java.util.List;

public class StatCalculator {

    // Method to calculate average for Integer list
    public static double calculateAverage(List<Integer> list) {
        // Check if list is null or empty to prevent errors
        if (list == null || list.isEmpty()) {
            return 0.0;
        }
        
        int sum = 0;
        // Use basic for-loop to calculate sum
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i);
        }
        
        // Return average (casting to double for decimal precision)
        return (double) sum / list.size();
    }

    // Method to calculate average for Double list
    public static double calculateAverageDouble(List<Double> list) {
        if (list == null || list.isEmpty()) {
            return 0.0;
        }
        
        double sum = 0.0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i);
        }
        
        return sum / list.size();
    }

    // Method to find the minimum value (Integer)
    public static int getMinInt(List<Integer> list) {
        if (list == null || list.isEmpty()) return 0;
        
        // Assume the first element is the minimum
        int min = list.get(0);
        
        // Iterate through the list to find the actual minimum
        for (int i = 1; i < list.size(); i++) {
            int current = list.get(i);
            if (current < min) {
                min = current;
            }
        }
        return min;
    }
    // Method to find the maximum value (Integer)
    public static int getMaxInt(List<Integer> list) {
        if (list == null || list.isEmpty()) return 0;
        
        // Assume the first element is the maximum
        int max = list.get(0);
        
        for (int i = 1; i < list.size(); i++) {
            int current = list.get(i);
            if (current > max) {
                max = current;
            }
        }
        return max;
    }

    // Method to find the minimum value (Double)
    public static double getMinDouble(List<Double> list) {
        if (list == null || list.isEmpty()) return 0.0;
        
        double min = list.get(0);
        
        for (int i = 1; i < list.size(); i++) {
            double current = list.get(i);
            if (current < min) {
                min = current;
            }
        }
        return min;
    }

    // Method to find the maximum value (Double)
    public static double getMaxDouble(List<Double> list) {
        if (list == null || list.isEmpty()) return 0.0;
        
        double max = list.get(0);
        
        for (int i = 1; i < list.size(); i++) {
            double current = list.get(i);
            if (current > max) {
                max = current;
            }
        }
        return max;
    }
}