package edu.ntnu.model;
/**
 * Represents a registered person in the activity register application.
 *
 * <p>Each person can register activities
 * and participate in groups
 */
public class Person {
    private final String name;
    /**
     * creates a person with the specified name.
     *
     * @param name the name of the person
     * @throws IllegalArgumentException if the name is null or blank
     */
    public Person(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cant be null or blank");
        }
        this.name = name.trim();
    }
    /**
     * Returns the name of the person.
     *
     * @return the person's name
     */
    public String getName() {
        return name;
    }
}
