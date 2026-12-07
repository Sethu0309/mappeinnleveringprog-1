package edu.ntnu.ui;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
/**
 * Handles and validates console input.
 *
 * <p>These are reusable methods for reading text, integers,
 * dates and confirmations. Invalid input is handled by
 * allowing the user to retry.
 */
public class InputHandler {

    private final Scanner scanner;
    private SelectionHandler selectionHandler;
    /**
     * Creates an input handler that reads from the console.
     */
    public InputHandler() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Reads a nonblank string from the user.
     *
     * @param prompt the message displayed to the user
     * @return the validated string
     */
    public String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            if (!input.isBlank()) {
                return input;
            }

            System.out.println("Input cannot be blank. Please try again.");
        }
    }
    /**
     * Reads an integer within the specified inclusive range.
     *
     * @param prompt the message displayed to the user
     * @param min the minimum accepted value
     * @param max the maximum accepted value
     * @return the validated integer
     */
    public int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);

            try {
                int value = Integer.parseInt(scanner.nextLine().trim());

                if (value >= min && value <= max) {
                    return value;
                }

                System.out.println("Enter a number between " + min + " and " + max);

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    /**
     * Reads a valid date in YYYY-MM-DD format.
     *
     * @param prompt the message displayed to the user
     * @return the validated date
     */
    public LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use YYYY-MM-DD.");
            }
        }
    }
    /**
     * Reads a yes or no confirmation from the user.
     *
     * @param prompt the message displayed to the user
     * @return true for yes, false for no
     */
    public boolean readYesNo(String prompt) {
        while (true){
            String input = readString(prompt);

            if (input.equalsIgnoreCase("y")) {
                return true;
            }

            if (input.equalsIgnoreCase("n")) {
                return false;
            }

            System.out.println("Please enter y or n.");
        }

    }


}