
package edu.ntnu.ui;

import edu.ntnu.model.Activity;
import edu.ntnu.model.Group;
import edu.ntnu.model.Person;
import edu.ntnu.register.ActivityRegister;
import edu.ntnu.register.GroupRegister;
import edu.ntnu.register.PersonRegister;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Handles user interaction and presentation of activities.
 *
 * <p>Provides a menu console interface for managing
 * activities, persons, groups, sharing and statistics.
 */
public class UserInterface {

    private ActivityRegister activityRegister;
    private PersonRegister personRegister;
    private GroupRegister groupRegister;
    private InputHandler inputHandler;

    /**
     * Initializes application resources.
     */
    public void init() {
        activityRegister = new ActivityRegister();
        personRegister = new PersonRegister();
        groupRegister = new GroupRegister();
        inputHandler = new InputHandler();

        initializeSampleData();
    }

    /**
     * shows the registers with sample persons, groups and activities
     * for demonstration and testing purposes.
     */
    private void initializeSampleData() {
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

        fitnessClub.addMember(per);
        fitnessClub.addMember(astrid);
        fitnessClub.addMember(sethu);

        groupRegister.addGroup(swimmingClub);
        groupRegister.addGroup(fitnessClub);

        Activity activity1 = new Activity(
                sethu,
                LocalDateTime.now(),
                "Swimming",
                "2000m freestyle"
        );

        Activity activity2 = new Activity(
                jonas,
                LocalDateTime.now().minusDays(2),
                "Running",
                "200m run outdoor"
        );

        Activity activity3 = new Activity(
                per,
                LocalDateTime.now().minusDays(1),
                "Lifting",
                "Chest and triceps workout"
        );

        Activity activity4 = new Activity(
                astrid,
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
    }

    /**
     * Displays the available options in the main menu.
     */
    private void displayMainMenu() {
        System.out.println("""

        =================================
                ACTIVITY REGISTER
        =================================
        1. Register activity
        2. Display all activities
        3. Search activities
        4. Remove activity
        5. Manage persons
        6. Manage groups
        7. Manage activity sharing
        8. Display statistics
        9. Edit activity
        0. Exit
        =================================
        """);
    }

    /**
     * Starts the interactive application menu.
     */
    public void start() {
        boolean running = true;

        while (running) {
            displayMainMenu();

            int choice = inputHandler.readInt("Enter your choice: ", 0, 9);

            switch (choice) {
                case 0 -> running = false;
                case 2 -> displayAllActivities();
                default -> System.out.println("Not implemented yet.");
            }
        }

        System.out.println("Goodbye!");
    }

    /**
     * Displays all registered activities in chronological order.
     * Displays a message if the register is empty.
     */
    private void displayAllActivities() {
        if (activityRegister.getActivityCount() == 0) {
            System.out.println("No activities registered.");
            return;
        }

        for (Activity activity : activityRegister.getAllActivities()) {
            printActivity(activity);
        }
    }

    /**
     * Displays the information of an activity.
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
    /**
     * Allows the user to select a registered person.
     *
     * @return the selected person, or null if cancelled or unavailable
     */
    private Person selectPerson(){
        List<Person> persons = personRegister.getAllPersons();
        if (persons.isEmpty()) {
            System.out.println("No registered persons.");
            return null;
        }
        for (int i = 0; i < persons.size(); i++) {
            System.out.println((i + 1) + ". " + persons.get(i).getName());
        }
        System.out.println("0. Cancel");

        int choice = inputHandler.readInt(
                "Select person: ", 0, persons.size());
        if (choice == 0) {
            return null;
        }
        return persons.get(choice - 1);
    }
    /**
     * Allows the user to select a registered group.
     *
     * @return the selected group, or null if cancelled or unavailable
     */
    private Group selectGroup(){
        List<Group> groups = groupRegister.getAllGroups();

        if (groups.isEmpty()) {
            System.out.println("No registered groups.");
            return null;
        }
        for (int i = 0; i < groups.size(); i++) {
            System.out.println((i + 1) + ". " + groups.get(i).getName());
        }
        System.out.println("0. Cancel");

        int choice = inputHandler.readInt(
                "Select group: ", 0, groups.size());

        if (choice == 0) {
            return null;
        }

        return groups.get(choice - 1);
    }
    /**
     * Allows the user to select a registered activity.
     *
     * @return the selected activity, or null if cancelled or unavailable
     */
    private Activity selectActivity(){
        List<Activity> activities = activityRegister.getAllActivities();
        if (activities.isEmpty()) {
            System.out.println("No registered activities.");
            return null;
        }
        for (int i = 0; i < activities.size(); i++) {
            Activity activity = activities.get(i);

            System.out.println((i + 1) + ". "
                    + activity.getTitle() + " - "
                    + activity.getLogger().getName() + " - "
                    + activity.getRegistrationTime());
        }
        System.out.println("0. Cancel");

        int choice = inputHandler.readInt(
                "Select activity: ", 0, activities.size());

        if (choice == 0) {
            return null;
        }

        return activities.get(choice - 1);
    }

}
