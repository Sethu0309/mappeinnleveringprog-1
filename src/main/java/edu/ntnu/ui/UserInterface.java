package edu.ntnu.ui;
import edu.ntnu.model.Activity;
import edu.ntnu.register.ActivityRegister;
import java.time.LocalDate;
import java.time.LocalDateTime;
/**
 * Handles user interaction and presentation of activities.
 *
 * handles user interface by creating and displaying sample activities.
 */
public class UserInterface {
    private ActivityRegister activityRegister;
    /**
     * Initializes application resources
     */
    public void init() {
        activityRegister = new ActivityRegister();
    }
    /**
     * Start method used so that the application can create and display
     * sample activities.
     */
    public void start() {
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

        activityRegister.addActivity(activity1);
        activityRegister.addActivity(activity2);
        activityRegister.addActivity(activity3);
        activityRegister.addActivity(activity4);

        System.out.println("\n--- All registered activities ---");

        for (Activity activity : activityRegister.getAllActivities()) {
            printActivity(activity);
        }


        LocalDate searchDate =  LocalDate.now();

        System.out.println("\n--- Activities on " + searchDate + " ---");

        for (Activity activity : activityRegister.findActivitiesByDate(searchDate)) {
            printActivity(activity);
        }

        System.out.println("\n--- Removing activity ---");
        activityRegister.removeActivity(activity1);

        System.out.println("\n--- Remaining activities ---");

        for (Activity activity : activityRegister.getAllActivities()) {
            printActivity(activity);
        }

        System.out.println("Total activities: "
                + activityRegister.getActivityCount());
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
