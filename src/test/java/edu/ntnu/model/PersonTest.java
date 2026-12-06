
package edu.ntnu.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Tests person creation and name validation.
 */
class PersonTest {

    @Test
    void createValidPerson() {
        Person person = new Person("Sethu");
        assertEquals("Sethu", person.getName());
    }

    @Test
    void nameIsTrimmed() {
        Person person = new Person("  Sethu  ");
        assertEquals("Sethu", person.getName());
    }

    @Test
    void nullNameThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Person(null));
    }

    @Test
    void blankNameThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Person("   "));
        assertThrows(IllegalArgumentException.class,
                () -> new Person(""));
    }
}
