
package edu.ntnu.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests group creation and membership management.
 *
 */
class GroupTest {

    private Group group;
    private Person person;

    @BeforeEach
    void setUp() {
        group = new Group("Swimming Club");
        person = new Person("Sethu");
    }

    @Test
    void createValidGroup() {
        assertEquals("Swimming Club", group.getName());
        assertEquals(0, group.getMemberCount());
    }

    @Test
    void invalidGroupNameThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Group(null));
        assertThrows(IllegalArgumentException.class,
                () -> new Group(""));
        assertThrows(IllegalArgumentException.class,
                () -> new Group("   "));
    }

    @Test
    void addMemberSuccessfully() {
        assertTrue(group.addMember(person));
        assertTrue(group.hasMember(person));
        assertEquals(1, group.getMemberCount());
    }

    @Test
    void duplicateMemberIsRejected() {
        group.addMember(person);

        assertFalse(group.addMember(person));
        assertEquals(1, group.getMemberCount());
    }

    @Test
    void removeMemberSuccessfully() {
        group.addMember(person);

        assertTrue(group.removeMember(person));
        assertFalse(group.hasMember(person));
        assertFalse(group.removeMember(person));
        assertEquals(0, group.getMemberCount());
    }

    @Test
    void nullMemberThrowsException() {
        assertThrows(NullPointerException.class,
                () -> group.addMember(null));
        assertThrows(NullPointerException.class,
                () -> group.removeMember(null));
        assertThrows(NullPointerException.class,
                () -> group.hasMember(null));
    }

    @Test
    void memberCollectionIsProtected() {
        group.addMember(person);
        group.getMembers().clear();

        assertTrue(group.hasMember(person));
        assertEquals(1, group.getMemberCount());
    }
}
