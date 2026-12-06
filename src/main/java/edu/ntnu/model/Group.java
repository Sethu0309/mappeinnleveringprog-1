package edu.ntnu.model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
/**
 * Represents a named group of registered persons.
 *
 * <p>The HashSet is used to prevent duplicate memberships
 * and provide efficient membership checks.
 * Defensive copies are also protected by the internal member collection.
 */
public class Group {

    private final String name;
    private final Set<Person> members;
    /**
     * Creates an empty group with the specified name.
     *
     * @param name the name of the group
     * @throws IllegalArgumentException if the name is null or blank
     */
    public Group(String name){
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Group name cannot be null or blank");
        }
        this.name = name.trim();
        this.members = new HashSet<>();
    }
    /**
     * Returns the name of the group.
     *
     * @return the group name
     */
    public String getName() {
        return name;
    }
    /**
     * Adds a person to the group.
     *
     * @param person the person to add
     * @return true if added, or false if already a member
     * @throws NullPointerException if the person is null
     */
    public boolean addMember(Person person) {
        Objects.requireNonNull(person, "Person cannot be null");
        return members.add(person);
    }
    /**
     * Removes a person from the group.
     *
     * @param person the person to remove
     * @return true if removed, or false if not a member
     * @throws NullPointerException if the person is null
     */
    public boolean removeMember(Person person) {
        Objects.requireNonNull(person, "Person cannot be null");
        return members.remove(person);
    }
    /**
     * Checks whether a person is a member of the group.
     *
     * @param person the person to check
     * @return true if the person is a member, otherwise false
     * @throws NullPointerException if the person is null
     */
    public boolean hasMember(Person person) {
        Objects.requireNonNull(person, "Person cannot be null");
        return members.contains(person);
    }
    /**
     * Returns a copy of the group's member collection.
     *
     * @return a set containing all group members
     */
    public Set<Person> getMembers() {
        return new HashSet<>(members);
    }
    /**
     * Returns the number of members in the group.
     *
     * @return the number of group members
     */
    public int getMemberCount() {
        return members.size();
    }

}