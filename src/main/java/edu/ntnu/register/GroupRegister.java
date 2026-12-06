package edu.ntnu.register;

import edu.ntnu.model.Group;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Manages a collection of registered groups.
 *
 * <p>Uses an ArrayList to store groups with unique names.
 * Supports non-case-sensitive searches and protects the
 * internal collection through defensive copying.
 */
public class GroupRegister {

    private final List<Group> groups;

    /**
     * Creates an empty group register.
     */
    public GroupRegister() {
        this.groups = new ArrayList<>();
    }

    /**
     * Searches for a registered group by name, ignoring case.
     *
     * @param name the group name to search for
     * @return the matching group, or null if not found
     * @throws IllegalArgumentException if the name is null or blank
     */
    public Group findGroupByName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        for (Group group : groups) {
            if (group.getName().equalsIgnoreCase(name.trim())) {
                return group;
            }
        }
        return null;
    }

    /**
     * Adds a group to the register.
     *
     * @param group the group to register
     * @throws NullPointerException     if the group is null
     * @throws IllegalArgumentException if the name is already registered
     */
    public void addGroup(Group group) {
        Objects.requireNonNull(group, "Group cannot be null");

        if (findGroupByName(group.getName()) != null) {
            throw new IllegalArgumentException("Group is already registered");
        }
        groups.add(group);
    }

    /**
     * Returns a copy of all registered groups.
     *
     * @return a list of registered groups
     */
    public List<Group> getAllGroups() {
        return new ArrayList<>(groups);
    }

    /**
     * Returns the number of registered groups.
     *
     * @return the number of groups
     */
    public int getGroupCount() {
        return groups.size();
    }

}