package com.group.healthtracker;

import com.group.healthtracker.ui.MenuSystem;

/*
 * HealthApp (Main Entry Point)
 * Keeps the main method clean by delegating logic to MenuSystem.
 */
public class HealthApp {

    public static void main(String[] args) {
        // Initialize the UI system
        MenuSystem menu = new MenuSystem();
        
        // Start the application
        menu.start();
    }
}