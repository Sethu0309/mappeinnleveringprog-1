package edu.ntnu.model;

import java.util.Objects;
import java.time.LocalDateTime;

public class Activity {
    private final String loggerName;
    private String title;
    private String description;
    private final LocalDateTime registrationTime;

    public void setDescription(String description) {
        validateText(description, "Description");
        this.description = description;
    }

    public void setTitle(String title) {
        validateText(title, "Title");
        this.title = title;
    }

    public LocalDateTime getRegistrationTime() {
        return registrationTime;
    }

    public String getDescription() {
        return description;
    }

    public String getTitle() {
        return title;
    }

    public String getLoggerName() {
        return loggerName;
    }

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

    private static void validateText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or blank");
        }
    }

}

