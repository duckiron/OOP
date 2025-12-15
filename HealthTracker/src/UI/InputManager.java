package UI;

import java.util.Scanner;

public class InputManager {

    // Scanner object to read input from the keyboard
    private static final Scanner sc = new Scanner(System.in);

    // Method to get menu selection (Integer) safely
  
    public static int getMenuNumber(String message) {
        // Loop indefinitely until a valid number is entered
        while (true) {
            System.out.print(message);
            try {
                // Read the whole line and parse it to an integer
                String line = sc.nextLine();
                return Integer.parseInt(line);
            } catch (Exception e) {
                // Handle the error if the input is not a number
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Method to get date input and normalize the format
    public static String getDate(String message) {
        System.out.print(message);
        String raw = sc.nextLine().trim();
        return normalizeDate(raw);
    }

    // Helper method to standardize date format to YYYY-MM-DD
    private static String normalizeDate(String input) {
        // Split the input string by any non-digit character
        String[] parts = input.trim().split("[^0-9]");
        StringBuilder sb = new StringBuilder();

        int count = 0;
        // Iterate through the parts and append them if not empty
        for (String p : parts) {
            if (!p.isEmpty()) {
                sb.append(p).append("-");
                count++;
            }
        }

        // If we don't have exactly 3 parts (Year, Month, Day), return original input
        if (count != 3) {
            return input; 
        }

        // Remove the last hyphen and split again to format numbers
        String[] nums = sb.toString().split("-");

        String y = nums[0];
        // Add leading zero if month/day is single digit (e.g., "1" -> "01")
        String m = (nums[1].length() == 1) ? "0" + nums[1] : nums[1];
        String d = (nums[2].length() == 1) ? "0" + nums[2] : nums[2];

        return y + "-" + m + "-" + d;
    }

    // Method to get a general integer input

    public static int getInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    // Method to get a double (decimal) input
    public static double getDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    // Method to get a simple string input
    public static String getString(String message) {
        System.out.print(message);
        return sc.nextLine();
    }

    // Method to confirm if the user wants to overwrite data
    public static boolean confirmOverwrite() {
        System.out.print("Record already exists. Overwrite? (y/n): ");
        String ans = sc.nextLine().trim();
        
        // Return true if the answer is "y" or "Y"
        return ans.equalsIgnoreCase("y");
    }
}