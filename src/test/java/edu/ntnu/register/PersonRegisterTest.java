
package edu.ntnu.register;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.ntnu.model.Person;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests person registration, searching, validation and encapsulation.
 *
 */
class PersonRegisterTest {

    private PersonRegister register;
    private Person person;

    @BeforeEach
    void setUp() {
        register = new PersonRegister();
        person = new Person("Sethu");
    }

    @Test
    void addPersonSuccessfully() {
        register.addPerson(person);

        assertEquals(1, register.getPersonCount());
        assertTrue(register.getAllPersons().contains(person));
    }

    @Test
    void findPersonIgnoringCase() {
        register.addPerson(person);

        assertEquals(person, register.findPersonByName("SETHU"));
        assertEquals(person, register.findPersonByName(" sethu "));
    }

    @Test
    void findUnregisteredPersonReturnsNull() {
        assertNull(register.findPersonByName("Jonas"));
    }

    @Test
    void duplicatePersonThrowsException() {
        register.addPerson(person);

        assertThrows(IllegalArgumentException.class,
                () -> register.addPerson(new Person("sethu")));

        assertEquals(1, register.getPersonCount());
    }

    @Test
    void addNullPersonThrowsException() {
        assertThrows(NullPointerException.class,
                () -> register.addPerson(null));

        assertEquals(0, register.getPersonCount());
    }

    @Test
    void invalidSearchNameThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> register.findPersonByName(null));

        assertThrows(IllegalArgumentException.class,
                () -> register.findPersonByName(" "));
    }

    @Test
    void returnedListDoesNotExposeInternalRegister() {
        register.addPerson(person);
        register.getAllPersons().clear();

        assertEquals(1, register.getPersonCount());
    }
}
