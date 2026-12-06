package edu.ntnu.model;
import java.time.LocalDateTime;

public class Activity  {
    private  final String loggerName;
    private String title;
    private String description;
    private final LocalDateTime registrationTime;

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTitle(String title) {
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
        this.loggerName = loggerName;
        this.registrationTime = registrationTime;
        this.title = title;
        this.description = description;
    }


}

