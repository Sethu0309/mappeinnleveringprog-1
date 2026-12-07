package edu.ntnu.ui;

import edu.ntnu.model.Activity;
import edu.ntnu.model.Group;
import edu.ntnu.model.Person;
import edu.ntnu.register.ActivityRegister;
import edu.ntnu.register.GroupRegister;
import edu.ntnu.register.PersonRegister;
import java.util.List;

/**
 * Handles interactive selection of registered persons,
 * groups and activities.
 */
public class SelectionHandler {

    private final ActivityRegister activityRegister;
    private final PersonRegister personRegister;
    private final GroupRegister groupRegister;
    private final InputHandler inputHandler;

    /**
     * Creates a handler for interactive object selection.
     *
     * @param activityRegister the activity register
     * @param personRegister the person register
     * @param groupRegister the group register
     * @param inputHandler the console input handler
     */
    public SelectionHandler(
            ActivityRegister activityRegister,
            PersonRegister personRegister,
            GroupRegister groupRegister,
            InputHandler inputHandler) {

        this.activityRegister = activityRegister;
        this.personRegister = personRegister;
        this.groupRegister = groupRegister;
        this.inputHandler = inputHandler;
    }

    /**
     * Allows the user to select a registered person.
     *
     * @return the selected person, or null if cancelled or unavailable
     */
    public Person selectPerson() {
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
    public Group selectGroup() {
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
    public Activity selectActivity() {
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