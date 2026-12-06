package edu.ntnu.ui;

import edu.ntnu.model.Activity;
import edu.ntnu.model.Group;
import edu.ntnu.model.Person;
import edu.ntnu.register.ActivityRegister;
import edu.ntnu.register.GroupRegister;
import edu.ntnu.register.PersonRegister;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * Handles user interaction and presentation of activities.
 * <p>
 * handles user interface by creating and displaying sample activities.
 */
public class UserInterface {
    private ActivityRegister activityRegister;
    private PersonRegister personRegister;
    private GroupRegister groupRegister;

    /**
     * Initializes application resources
     */
    public void init() {
        activityRegister = new ActivityRegister();
        personRegister = new PersonRegister();
        groupRegister = new GroupRegister();
    }

    /**
     * Start method used so that the application can create and display
     * sample activities.
     */
    public void start() {
        Person sethu = new Person("Sethu");
        Person jonas = new Person("Jonas");
        Person per = new Person("Per");
        Person astrid = new Person("Astrid");
        Group swimmingClub = new Group("Swimming Club");
        Group fitnessClub = new Group("Fitness Club");

        personRegister.addPerson(sethu);
        personRegister.addPerson(jonas);
        personRegister.addPerson(per);
        personRegister.addPerson(astrid);
        swimmingClub.addMember(sethu);
        swimmingClub.addMember(jonas);
        groupRegister.addGroup(swimmingClub);
        groupRegister.addGroup(fitnessClub);
        fitnessClub.addMember(per);
        fitnessClub.addMember(astrid);
        fitnessClub.addMember(sethu);

        Activity activity1 = new Activity(
                sethu,
                LocalDateTime.now(),
                "Swimming",
                "2000m freestyle"
        );

        Activity activity2 = new Activity(jonas,
                LocalDateTime.now(),
                "Running",
                "200m run outdoor"
        );
        Activity activity3 = new Activity(per,
                LocalDateTime.now(),
                "Lifting",
                "Chest and triceps workout"
        );
        Activity activity4 = new Activity(astrid,
                LocalDateTime.now(),
                "Treadmill",
                "10km incline walk"
        );

        activityRegister.addActivity(activity1);
        activityRegister.addActivity(activity2);
        activityRegister.addActivity(activity3);
        activityRegister.addActivity(activity4);
        activity1.shareWithPerson(jonas);
        activity2.shareWithGroup(fitnessClub);
        activity3.shareWithGroup(swimmingClub);

        System.out.println("\n--- All registered activities ---");

        for (Activity activity : activityRegister.getAllActivities()) {
            printActivity(activity);
        }


        LocalDate searchDate = LocalDate.now();

        System.out.println("\n--- Activities on " + searchDate + " ---");

        for (Activity activity : activityRegister.findActivitiesByDate(searchDate)) {
            printActivity(activity);
        }
        System.out.println("\n--- Activities registered by Sethu ---");

        for (Activity activity : activityRegister.findActivitiesByLogger(sethu)) {
            printActivity(activity);
        }
        System.out.println("\n--- Activities within the last 3 days ---");

        for (Activity activity : activityRegister.findActivitiesByDateRange(
                LocalDate.now().minusDays(3), LocalDate.now())) {
            printActivity(activity);
        }
        System.out.println("\n--- Keyword search: Swimming ---");

        for (Activity activity : activityRegister.findActivitiesByKeyword("Swimming")) {
            printActivity(activity);
        }
        System.out.println("\n--- Activities shared with Jonas ---");

        for (Activity activity : activityRegister.findActivitiesSharedWith(jonas)) {
            printActivity(activity);
        }
        System.out.println("\n--- Activity statistics ---");

        Map<Person, Integer> statistics =
                activityRegister.getActivityCountPerPerson();
        for (Person person : personRegister.getAllPersons()) {
            System.out.println(person.getName() + ": "
                    + statistics.getOrDefault(person, 0));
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
        System.out.println("Logger: " + activity.getLogger().getName());
        System.out.println("Title: " + activity.getTitle());
        System.out.println("Description: " + activity.getDescription());
        System.out.println("Registration Time: " + activity.getRegistrationTime());
        System.out.println("Visibility: "
                + (activity.isPrivate() ? "Private" : "Shared"));
        for (Person person : activity.getSharedPersons()) {
            System.out.println("Shared with person: " + person.getName());
        }

        for (Group group : activity.getSharedGroups()) {
            System.out.println("Shared with group: " + group.getName());
        }
        System.out.println("-------------------------------");
    }


}
