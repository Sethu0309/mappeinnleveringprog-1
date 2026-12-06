package edu.ntnu.model;

import java.util.Objects;
import java.time.LocalDateTime;

/**
 * Represents an activity registered in the activity register.
 *
 * <p>The activity contains the name of the person who registered it as well as a
 * title, description and the registration date and time for the activity.
 * A String is used to store  information while LocalDateTime
 * is used to represent both the registration date and time
 *
 * <p>The logger name and registration time are non changeable after their
 * creation. The title and description however can be modified to allow
 * corrections to the activity information.
 *
 * <p>Invalid text values are handled and rejected using IllegalArgumentException,
 * a null registration time results in a NullPointerException.
 */
public class Activity {
    private final String loggerName;
    private String title;
    private String description;
    private final LocalDateTime registrationTime;
    /**
     * Updates the description of the activity.
     *
     * @param description the new activity description
     * @throws IllegalArgumentException if the description is null or blank
     */
    public void setDescription(String description) {
        validateText(description, "Description");
        this.description = description;
    }
    /**
     * Updates the title of the activity.
     *
     * @param title the new activity title
     * @throws IllegalArgumentException if the title is null or blank
     */
    public void setTitle(String title) {
        validateText(title, "Title");
        this.title = title;
    }
    /**
     * Returns the date and time when the activity was registered.
     *
     * @return the registration date and time
     */
    public LocalDateTime getRegistrationTime() {
        return registrationTime;
    }
    /**
     * Returns the description of the activity.
     *
     * @return the activity description
     */
    public String getDescription() {
        return description;
    }
    /**
     * Returns the title of the activity.
     *
     * @return the activity title
     */
    public String getTitle() {
        return title;
    }
    /**
     * Returns the name of the person who registered the activity.
     *
     * @return the logger name
     */
    public String getLoggerName() {
        return loggerName;
    }

    /**
     * Creates a new activity with the specified information.
     *
     * @param loggerName the name of the person registering the activity
     * @param registrationTime the date and time of registration
     * @param title the title of the activity
     * @param description the description of the activity
     * @throws IllegalArgumentException if any text parameter is null or blank
     * @throws NullPointerException if the registration time is null
     */

    public Activity(String loggerName, LocalDateTime registrationTime, String title, String description) {
        validateText(loggerName, "Logger name");
        validateText(title, "Title");
        validateText(description, "Description");
        Objects.requireNonNull(registrationTime, "Registration time cannot be null");
        this.loggerName = loggerName;
        this.registrationTime = registrationTime;
        this.title = title;
        this.description = description;
    }
    /**
     * Validates that a text value is neither null nor blank.
     *
     * @param value the text value to validate
     * @param fieldName the name of the field being validated
     * @throws IllegalArgumentException if the value is null or blank
     */
    private static void validateText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or blank");
        }
    }

}

