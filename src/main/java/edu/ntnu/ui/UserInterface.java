
package edu.ntnu.ui;

import edu.ntnu.model.Activity;
import edu.ntnu.model.Group;
import edu.ntnu.model.Person;
import edu.ntnu.register.ActivityRegister;
import edu.ntnu.register.GroupRegister;
import edu.ntnu.register.PersonRegister;
import java.time.LocalDateTime;
import java.util.List;
import java.time.LocalDate;
import java.util.Map;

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
                case 1 -> registerActivity();
                case 2 -> displayAllActivities();
                case 3 -> searchActivities();
                case 4 -> removeActivity();
                case 5 -> managePersons();
                case 6 -> manageGroups();
                case 7 -> manageSharing();
                case 8 -> displayStatistics();
                case 9 -> editActivity();
                default -> throw new IllegalStateException("Unexpected choice.");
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
    private Person selectPerson() {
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
    private Group selectGroup() {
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
    private Activity selectActivity() {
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

    /**
     * Registers an activity using an existing or newly registered person.
     */
    private void registerActivity() {
        System.out.println("1. Select existing person");
        System.out.println("2. Register new person");
        System.out.println("0. Cancel");

        int choice = inputHandler.readInt("Select option: ", 0, 2);

        Person logger;

        if (choice == 0) {
            return;
        } else if (choice == 1) {
            logger = selectPerson();
        } else {
            String name = inputHandler.readString("Enter name: ");
            logger = personRegister.findPersonByName(name);

            if (logger == null) {
                logger = new Person(name);
                personRegister.addPerson(logger);
            }
        }

        if (logger == null) {
            return;
        }
        String title = inputHandler.readString("Enter title: ");
        String description = inputHandler.readString("Enter description: ");

        Activity activity = new Activity(
                logger, LocalDateTime.now(), title, description);

        activityRegister.addActivity(activity);
        System.out.println("Activity successfully registered.");

    }

    /**
     * Removes a selected activity after user confirmation.
     */
    private void removeActivity() {
        Activity activity = selectActivity();

        if (activity == null) {
            return;
        }

        boolean confirmed = inputHandler.readYesNo(
                "Are you sure you want to remove this activity? (y/n): ");

        if (confirmed) {
            activityRegister.removeActivity(activity);
            System.out.println("Activity successfully removed.");
        } else {
            System.out.println("Removel cancelled.");
        }
    }

    /**
     * Allows the user to modify a registered activity.
     */
    private void editActivity() {
        Activity activity = selectActivity();

        if (activity == null) {
            return;
        }

        System.out.println("""
                1. Change title
                2. Change description
                3. Change both
                0. Cancel
                """);

        int choice = inputHandler.readInt("Select option: ", 0, 3);

        switch (choice) {
            case 0 -> {
                return;
            }
            case 1 -> activity.setTitle(
                    inputHandler.readString("Enter new title: "));
            case 2 -> activity.setDescription(
                    inputHandler.readString("Enter new description: "));
            case 3 -> {
                activity.setTitle(inputHandler.readString("Enter new title: "));
                activity.setDescription(inputHandler.readString("Enter new description: "));
            }
            default -> throw new IllegalStateException("Unexpected choice.");
        }

        System.out.println("Activity successfully updated.");
    }

    /**
     * Displays the person management menu.
     */
    private void managePersons() {
        System.out.println("""
                1. Register person
                2. Display all persons
                0. Back
                """);

        int choice = inputHandler.readInt("Select option: ", 0, 2);

        switch (choice) {
            case 1 -> registerPerson();
            case 2 -> displayPersons();
            default -> {
                return;
            }
        }
    }

    /**
     * Registers a new person if the name is not already registered.
     */
    private void registerPerson() {
        String name = inputHandler.readString("Enter name: ");

        if (personRegister.findPersonByName(name) != null) {
            System.out.println("Person already registered.");
            return;
        }

        Person person = new Person(name);
        personRegister.addPerson(person);
        System.out.println("Person successfully registered.");
    }

    /**
     * Displays all registered persons.
     */
    private void displayPersons() {
        for (Person person : personRegister.getAllPersons()) {
            System.out.println(person.getName());
        }
    }

    /**
     * Creates a new group if its name is not already registered.
     */
    private void createGroup() {
        String name = inputHandler.readString("Enter group name: ");
        if (groupRegister.findGroupByName(name) != null) {
            System.out.println("Group already registered.");
            return;
        }

        Group group = new Group(name);
        groupRegister.addGroup(group);
        System.out.println("Group successfully created.");
    }

    /**
     * Displays all registered groups and their members.
     */
    private void displayGroups() {
        for (Group group : groupRegister.getAllGroups()) {
            System.out.println("Group: " + group.getName());
            System.out.println("Members: " + group.getMemberCount());

            for (Person person : group.getMembers()) {
                System.out.println("- " + person.getName());
            }

            System.out.println("-------------------------------");
        }
    }

    /**
     * Adds a selected person to a selected group.
     */
    private void addGroupMember() {
        Group group = selectGroup();

        if (group == null) {
            return;
        }

        Person person = selectPerson();

        if (person == null) {
            return;
        }

        if (group.addMember(person)) {
            System.out.println("Member successfully added.");
        } else {
            System.out.println("Person is already a member.");
        }
    }

    /**
     * Removes a selected person from a selected group.
     */
    private void removeGroupMember() {
        Group group = selectGroup();

        if (group == null) {
            return;
        }

        Person person = selectPerson();

        if (person == null) {
            return;
        }
        if (group.removeMember(person)) {
            System.out.println("Member successfully removed.");
        } else {
            System.out.println("Person is not a member of this group.");
        }

    }

    /**
     * Displays the group management menu.
     */
    private void manageGroups() {
        System.out.println("""
                1. Create group
                2. Display all groups
                3. Add group member
                4. Remove group member
                0. Back
                """);

        int choice = inputHandler.readInt("Select option: ", 0, 4);
        switch (choice) {
            case 1 -> createGroup();
            case 2 -> displayGroups();
            case 3 -> addGroupMember();
            case 4 -> removeGroupMember();
            case 0 -> {
                return;
            }
            default -> throw new IllegalStateException("Unexpected choice.");
        }


    }

    /**
     * Allows the user to manage activity sharing.
     */
    private void manageSharing() {
        Activity activity = selectActivity();

        if (activity == null) {
            return;
        }

        System.out.println("""
        1. Share with person
        2. Share with group
        3. Display sharing information
        4. Remove sharing with person
        5. Remove sharing with group
        0. Back
        """);

        int choice = inputHandler.readInt("Select option: ", 0, 5);

        switch (choice) {
            case 1 -> shareWithPerson(activity);
            case 2 -> shareWithGroup(activity);
            case 3 -> printActivity(activity);
            case 4 -> removePersonSharing(activity);
            case 5 -> removeGroupSharing(activity);
            case 0 -> {
                return;
            }
            default -> throw new IllegalStateException("Unexpected choice.");
        }
    }
    /**
     * Removes direct sharing with a selected person.
     *
     * @param activity the activity to modify
     */
    private void removePersonSharing(Activity activity){
        Person person = selectPerson();

        if (person == null) {
            return;
        }
        if (activity.removeSharedPerson(person)) {
            System.out.println("Direct sharing successfully removed.");
        } else {
            System.out.println("Activity is not directly shared with this person.");
        }
    }
    /**
     * Removes sharing with a selected group.
     *
     * @param activity the activity to modify
     */
    private void removeGroupSharing(Activity activity) {
        Group group = selectGroup();

        if (group == null) {
            return;
        }

        if (activity.removeSharedGroup(group)) {
            System.out.println("Group sharing successfully removed.");
        } else {
            System.out.println("Activity is not shared with this group.");
        }
    }

    /**
     * Shares an activity with a selected person.
     *
     * @param activity the activity to share
     */
    private void shareWithPerson(Activity activity) {
        Person person = selectPerson();

        if (person == null) {
            return;
        }
        if (person.equals(activity.getLogger())) {
            System.out.println("Cant share an activity with its own logger.");
            return;
        }
        if (activity.shareWithPerson(person)) {
            System.out.println("Activity successfully shared.");
        } else {
            System.out.println("Activity already shared with this person.");
        }
    }

    /**
     * Shares an activity with a selected group.
     *
     * @param activity the activity to share
     */
    private void shareWithGroup(Activity activity) {
        Group group = selectGroup();
        if (group == null) {
            return;
        }
        if (activity.shareWithGroup(group)) {
            System.out.println("Activity successfully shared with group.");
        } else {
            System.out.println("Activity already shared with this group.");
        }
    }

    /**
     * Displays a list of activities.
     *
     * @param activities the activities to display
     */
    private void displayActivities(List<Activity> activities) {
        if (activities.isEmpty()) {
            System.out.println("No matching activities found.");
            return;
        }

        for (Activity activity : activities) {
            printActivity(activity);
        }

        System.out.println("Total activities: " + activities.size());
    }

    /**
     * Displays the available activity search options.
     */
    private void searchActivities() {
        System.out.println("""
                1. Search by date
                2. Search by date range
                3. Search by logger
                4. Search by keyword
                5. Search activities shared with person
                6. Display private activities
                7. Display shared activities
                0. Back
                """);

        int choice = inputHandler.readInt("Select option: ", 0, 7);

        switch (choice) {
            case 1 -> searchByDate();
            case 2 -> searchByDateRange();
            case 3 -> searchByLogger();
            case 4 -> searchByKeyword();
            case 5 -> searchSharedActivities();
            case 6 -> displayActivities(
                    activityRegister.findPrivateActivities());
            case 7 -> displayActivities(
                    activityRegister.findSharedActivities());
            case 0 -> {
                return;
            }
            default -> throw new IllegalStateException("Unexpected choice.");
        }
    }

    private void searchByDate() {
        LocalDate date = inputHandler.readDate("Enter date (YYYY-MM-DD): ");

        displayActivities(activityRegister.findActivitiesByDate(date));
    }

    private void searchByDateRange() {
        LocalDate startDate = inputHandler.readDate("Enter start date: ");
        LocalDate endDate = inputHandler.readDate("Enter end date: ");

        if (startDate.isAfter(endDate)) {
            System.out.println("Start date cannot be after end date.");
            return;
        }

        displayActivities(
                activityRegister.findActivitiesByDateRange(startDate, endDate));
    }

    private void searchByLogger()

    {
        Person person = selectPerson();

        if (person == null) {
            return;
        }

        displayActivities(activityRegister.findActivitiesByLogger(person));
    }

    private void searchByKeyword ()

    {
        String keyword = inputHandler.readString("Enter keyword: ");

        displayActivities(activityRegister.findActivitiesByKeyword(keyword));
    }

    private void searchSharedActivities ()

    {
        Person person = selectPerson();

        if (person == null) {
            return;
        }

        displayActivities(activityRegister.findActivitiesSharedWith(person));
    }

    /**
     * Displays statistics for registered activities and persons.
     */
    private void displayStatistics(){
        System.out.println("===== STATISTICS =====");
        System.out.println("Total activities: " + activityRegister.getActivityCount());
        System.out.println("Total persons: " + personRegister.getPersonCount());
        System.out.println("Total groups: " + groupRegister.getGroupCount());
        Map<Person, Integer> activityCounts =
                activityRegister.getActivityCountPerPerson();
        System.out.println("Activities per person:");

        for (Person person : personRegister.getAllPersons()) {
            int count = activityCounts.getOrDefault(person, 0);
            System.out.println(person.getName() + ": " + count);
        }

    }


}
