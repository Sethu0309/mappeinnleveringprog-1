package edu.ntnu;

import edu.ntnu.ui.UserInterface;

/**
 * entry for the activity register application.
 */
public class Application {
    /**
     * Starts the activity register application.
     */
    public static void main(String[] args) {
        UserInterface ui = new UserInterface();
        ui.init();
        ui.start();
    }
}