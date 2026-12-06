package edu.ntnu.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents an activity registered in the activity register.
 *
 * <p>A Person object represents the person who registered the activity.
 * Strings store the title and description, while LocalDateTime
 * represents the registration date and time.
 *
 * <p>The logger and registration time cannot be changed after creation.
 * The title and description can be modified to allow corrections.
 *
 * <p>Invalid text values are rejected using IllegalArgumentException.
 * A null logger or registration time results in a NullPointerException.
 */
public class Activity {
    private final Person logger;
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
     * Returns the person who registered the activity.
     *
     * @return the person who registered the activity
     */
    public Person getLogger() {
        return logger;
    }

    /**
     * Creates a new activity with the specified information.
     *
     * @param logger the person registering the activity
     * @param registrationTime the date and time of registration
     * @param title the title of the activity
     * @param description the description of the activity
     * @throws IllegalArgumentException if any text parameter is null or blank
     * @throws NullPointerException if the logger or registration time is null
     */
    public Activity(Person logger, LocalDateTime registrationTime,
                    String title, String description) {
        this.logger = Objects.requireNonNull(logger, "Logger cannot be null");
        validateText(title, "Title");
        validateText(description, "Description");
        Objects.requireNonNull(registrationTime, "Registration time cannot be null");
        this.registrationTime = Objects.requireNonNull(
                registrationTime, "Registration time cannot be null");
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

