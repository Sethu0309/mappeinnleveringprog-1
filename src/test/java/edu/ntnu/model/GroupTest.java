package edu.ntnu.model;

import java.util.HashSet;
import java.util.Set;
import java.util.Objects;

public class Group {

    private final String name;
    private final Set<Person> members;

    public Group(String name){
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Group name cannot be null or blank");
        }
        this.name = name.trim();
        this.members = new HashSet<>();
    }

}