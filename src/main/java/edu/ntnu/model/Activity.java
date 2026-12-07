package edu.ntnu.model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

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
    private final Set<Person> sharedPersons;
    private final Set<Group> sharedGroups;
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
        this.registrationTime = Objects.requireNonNull(
                registrationTime, "Registration time cannot be null");
        this.title = title;
        this.description = description;
        this.sharedPersons = new HashSet<>();
        this.sharedGroups = new HashSet<>();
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
    /**
     * Shares the activity directly with a person.
     *
     * @param person the person to share the activity with
     * @return true if sharing was added, or false if already shared
     * @throws NullPointerException if the person is null
     * @throws IllegalArgumentException if the person is the logger
     */
    public boolean shareWithPerson(Person person) {
        Objects.requireNonNull(person, "Person cannot be null");
        if (person.equals(logger)) {
            throw new IllegalArgumentException("Cannot share activity with its own logger");
        }
        return sharedPersons.add(person);
    }
    /**
     * Shares the activity with a group.
     *
     * @param group the group to share the activity with
     * @return true if sharing was added, or false if already shared
     * @throws NullPointerException if the group is null
     */

    public boolean shareWithGroup(Group group) {
        Objects.requireNonNull(group, "Group cannot be null");
        return sharedGroups.add(group);
    }
    /**
     * Checks whether the activity has no sharing recipients.
     *
     * @return true if the activity is private, otherwise false
     */
    public boolean isPrivate() {
        return sharedPersons.isEmpty() && sharedGroups.isEmpty();
    }
    /**
     * Checks whether the activity is shared with a person directly
     * or through membership in a shared group.
     *
     * @param person the person to check
     * @return true if the activity is shared with the person
     * @throws NullPointerException if the person is null
     */
    public boolean isSharedWith(Person person){
        Objects.requireNonNull(person, "Person cannot be null");
        if (sharedPersons.contains(person)) {
            return true;
        }
        for (Group group : sharedGroups) {
            if (group.hasMember(person)) {
                return true;
            }
        }
        return false;
    }
    /**
     * Returns a copy of the persons directly sharing the activity.
     *
     * @return a set of direct sharing recipients
     */
    public Set<Person> getSharedPersons() {
        return new HashSet<>(sharedPersons);
    }
    /**
     * Returns a copy of the groups with which the activity is shared.
     *
     * @return a set of shared groups
     */
    public Set<Group> getSharedGroups() {
        return new HashSet<>(sharedGroups);
    }

    /**
     * Removes direct sharing with a person.
     *
     * @param person the person to remove
     * @return true if direct sharing was removed
     */
    public boolean removeSharedPerson(Person person) {
        Objects.requireNonNull(person, "Person cannot be null.");
        return sharedPersons.remove(person);
    }

    /**
     * Removes sharing with a group.
     *
     * @param group the group to remove
     * @return true if group sharing was removed
     * @throws NullPointerException if the group is null
     */
    public boolean removeSharedGroup(Group group) {
        Objects.requireNonNull(group, "Group cannot be null.");
        return sharedGroups.remove(group);
    }

}

