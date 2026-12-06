package edu.ntnu.register;

import edu.ntnu.model.Person;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/**
 * Manages a collection of registered persons
 *
 * <p>Uses an ArrayList to store persons and supports
 * case-insensitive name searches
 * Defensive copies protect the internal collection.
 */
public class PersonRegister {

    private final List<Person> persons;
    /**
     * Creates an empty person register.
     */
    public PersonRegister() {
        this.persons = new ArrayList<>();
    }
    /**
     * Searches for a registered person by name
     *
     * @param name the name to search for
     * @return the matching person, or null if no person is found
     * @throws IllegalArgumentException if the name is null or blank
     */
    public Person findPersonByName(String name){
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        for (Person person : persons) {
            if (person.getName().equalsIgnoreCase(name.trim())) {
                return person;
            }
        }
        return null;
    }
    /**
     * Adds a person to the register.
     *
     * @param person the person to register
     * @throws NullPointerException if the person is null
     * @throws IllegalArgumentException if the name is already registered
     */
    public void addPerson(Person person) {
        Objects.requireNonNull(person, "Person cannot be null");

        if (findPersonByName(person.getName()) != null) {
            throw new IllegalArgumentException("Person is already registered");
        }

        persons.add(person);
    }
    /**
     * Returns a copy of all registered persons.
     *
     * @return a list of registered persons
     */
    public List<Person> getAllPersons() {
        return new ArrayList<>(persons);
    }
    /**
     * Returns the number of registered persons.
     *
     * @return the number of persons in the register
     */
    public int getPersonCount() {
        return persons.size();
    }
}
