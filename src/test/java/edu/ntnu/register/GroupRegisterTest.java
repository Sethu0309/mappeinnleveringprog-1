
package edu.ntnu.register;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.ntnu.model.Group;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests group registration, searching and validation.
 *
 */
class GroupRegisterTest {

    private GroupRegister register;
    private Group group;

    @BeforeEach
    void setUp() {
        register = new GroupRegister();
        group = new Group("Swimming Club");
    }

    @Test
    void addGroupSuccessfully() {
        register.addGroup(group);

        assertEquals(1, register.getGroupCount());
        assertSame(group, register.getAllGroups().get(0));
    }

    @Test
    void findGroupByNameIgnoringCase() {
        register.addGroup(group);

        assertSame(group,
                register.findGroupByName("SWIMMING CLUB"));
        assertSame(group,
                register.findGroupByName(" Swimming Club "));
        assertNull(register.findGroupByName("Running Club"));
    }

    @Test
    void duplicateGroupThrowsException() {
        register.addGroup(group);

        assertThrows(IllegalArgumentException.class,
                () -> register.addGroup(new Group("swimming club")));

        assertEquals(1, register.getGroupCount());
    }

    @Test
    void invalidArgumentsThrowException() {
        assertThrows(NullPointerException.class,
                () -> register.addGroup(null));

        assertThrows(IllegalArgumentException.class,
                () -> register.findGroupByName(null));

        assertThrows(IllegalArgumentException.class,
                () -> register.findGroupByName(" "));

        assertEquals(0, register.getGroupCount());
    }

    @Test
    void returnedListDoesNotExposeInternalRegister() {
        register.addGroup(group);
        register.getAllGroups().clear();

        assertEquals(1, register.getGroupCount());
    }
}
