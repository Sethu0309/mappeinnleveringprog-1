package edu.ntnu.ui;
import edu.ntnu.model.Activity;
import java.time.LocalDateTime;
/**
 * Handles user interaction and presentation of activities.
 *
 * handles user interface by creating and displaying sample activities.
 */
public class UserInterface {
    /**
     * Initializes application resources
     */
    public void init(){
/**
 * Start method used so that the application can create and display
 * sample activities.
 */
    }
    public void start(){
        Activity activity1 = new Activity(
                "Sethu",
                LocalDateTime.now(),
                "Swimming",
                "2000m freestyle"
        );
        Activity activity2 = new Activity(
                "Jonas",
                LocalDateTime.now(),
                "Running",
                "200m run outdoor"
        );
        Activity activity3 = new Activity(
                "Per",
                LocalDateTime.now(),
                "Lifting",
                "Chest and triceps workout"
        );
        Activity activity4 = new Activity(
                "Astrid",
                LocalDateTime.now(),
                "Treadmill",
                "10km incline walk"
        );
        printActivity(activity1);
        printActivity(activity2);
        printActivity(activity3);
        printActivity(activity4);
    }
    /**
     * Displays the information of an activity
     *
     * @param activity the activity to display
     */
    private void printActivity(Activity activity) {
        System.out.println("Logger: " + activity.getLoggerName());
        System.out.println("Title: " + activity.getTitle());
        System.out.println("Description: " + activity.getDescription());
        System.out.println("Registration Time: " + activity.getRegistrationTime());
        System.out.println("-------------------------------");
    }
}
