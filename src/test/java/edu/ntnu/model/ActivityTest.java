
package edu.ntnu.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests activity creation as well as modification and input validation.
 *
 */
class ActivityTest {

    private Activity activity;
    private Person logger;
    private LocalDateTime registrationTime;

    @BeforeEach
    void setUp() {
        logger = new Person("Sethu");
        registrationTime = LocalDateTime.of(2026, 12, 6, 19, 0);

        activity = new Activity(
                logger, registrationTime, "Swimming", "2000m freestyle");
    }

    // Positive tests

    @Test
    void constructorStoresCorrectValues() {
        assertSame(logger, activity.getLogger());
        assertEquals("Swimming", activity.getTitle());
        assertEquals("2000m freestyle", activity.getDescription());
        assertEquals(registrationTime, activity.getRegistrationTime());
    }

    @Test
    void setTitleUpdatesTitle() {
        activity.setTitle("Running");
        assertEquals("Running", activity.getTitle());
    }

    @Test
    void setDescriptionUpdatesDescription() {
        activity.setDescription("3000m freestyle");
        assertEquals("3000m freestyle", activity.getDescription());
    }

    // Negative constructor tests

    @Test
    void constructorRejectsNullLogger() {
        assertThrows(NullPointerException.class,
                () -> new Activity(null, registrationTime,
                        "Swimming", "2000m freestyle"));
    }

    @Test
    void constructorRejectsNullRegistrationTime() {
        assertThrows(NullPointerException.class,
                () -> new Activity(logger, null,
                        "Swimming", "2000m freestyle"));
    }

    @Test
    void constructorRejectsInvalidTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> new Activity(logger, registrationTime,
                        null, "2000m freestyle"));

        assertThrows(IllegalArgumentException.class,
                () -> new Activity(logger, registrationTime,
                        "", "2000m freestyle"));

        assertThrows(IllegalArgumentException.class,
                () -> new Activity(logger, registrationTime,
                        "   ", "2000m freestyle"));
    }

    @Test
    void constructorRejectsInvalidDescription() {
        assertThrows(IllegalArgumentException.class,
                () -> new Activity(logger, registrationTime,
                        "Swimming", null));

        assertThrows(IllegalArgumentException.class,
                () -> new Activity(logger, registrationTime,
                        "Swimming", ""));

        assertThrows(IllegalArgumentException.class,
                () -> new Activity(logger, registrationTime,
                        "Swimming", "   "));
    }

    // Negative setter tests

    @Test
    void setTitleRejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class,
                () -> activity.setTitle(null));

        assertThrows(IllegalArgumentException.class,
                () -> activity.setTitle(""));

        assertThrows(IllegalArgumentException.class,
                () -> activity.setTitle("   "));
    }

    @Test
    void setDescriptionRejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class,
                () -> activity.setDescription(null));

        assertThrows(IllegalArgumentException.class,
                () -> activity.setDescription(""));

        assertThrows(IllegalArgumentException.class,
                () -> activity.setDescription("   "));
    }

    // Object state tests

    @Test
    void titleRemainsUnchangedAfterInvalidUpdate() {
        assertThrows(IllegalArgumentException.class,
                () -> activity.setTitle(""));

        assertEquals("Swimming", activity.getTitle());
    }

    @Test
    void descriptionRemainsUnchangedAfterInvalidUpdate() {
        assertThrows(IllegalArgumentException.class,
                () -> activity.setDescription(""));

        assertEquals("2000m freestyle", activity.getDescription());
    }

    @Test
    void loggerAndRegistrationTimeRemainUnchanged() {
        activity.setTitle("Running");
        activity.setDescription("5km outdoor run");

        assertSame(logger, activity.getLogger());
        assertEquals(registrationTime, activity.getRegistrationTime());
    }
    // Sharing and privacy tests

    @Test
    void activityIsPrivateByDefault() {
        assertTrue(activity.isPrivate());
        assertTrue(activity.getSharedPersons().isEmpty());
        assertTrue(activity.getSharedGroups().isEmpty());
    }

    @Test
    void shareActivityWithPerson() {
        Person recipient = new Person("Jonas");

        assertTrue(activity.shareWithPerson(recipient));
        assertTrue(activity.isSharedWith(recipient));
        assertFalse(activity.isPrivate());
        assertFalse(activity.isSharedWith(new Person("Per")));
    }

    @Test
    void shareActivityWithGroup() {
        Group group = new Group("Swimming Club");
        Person recipient = new Person("Jonas");

        group.addMember(recipient);
        activity.shareWithGroup(group);

        assertTrue(activity.isSharedWith(recipient));
        assertFalse(activity.isPrivate());
    }

    @Test
    void duplicateSharingIsRejected() {
        Person recipient = new Person("Jonas");
        Group group = new Group("Swimming Club");

        assertTrue(activity.shareWithPerson(recipient));
        assertFalse(activity.shareWithPerson(recipient));

        assertTrue(activity.shareWithGroup(group));
        assertFalse(activity.shareWithGroup(group));
    }

    @Test
    void sharingReflectsCurrentGroupMembership() {
        Group group = new Group("Swimming Club");
        Person recipient = new Person("Jonas");

        activity.shareWithGroup(group);

        assertFalse(activity.isSharedWith(recipient));

        group.addMember(recipient);
        assertTrue(activity.isSharedWith(recipient));

        group.removeMember(recipient);
        assertFalse(activity.isSharedWith(recipient));
    }

    @Test
    void sharingRejectsNullArguments() {
        assertThrows(NullPointerException.class,
                () -> activity.shareWithPerson(null));

        assertThrows(NullPointerException.class,
                () -> activity.shareWithGroup(null));

        assertThrows(NullPointerException.class,
                () -> activity.isSharedWith(null));

        assertTrue(activity.isPrivate());
    }

    @Test
    void sharingCollectionsAreProtected() {
        Person recipient = new Person("Jonas");
        Group group = new Group("Swimming Club");

        activity.shareWithPerson(recipient);
        activity.shareWithGroup(group);

        activity.getSharedPersons().clear();
        activity.getSharedGroups().clear();

        assertTrue(activity.isSharedWith(recipient));
        assertEquals(1, activity.getSharedGroups().size());
        assertFalse(activity.isPrivate());
    }
    @Test
    void testRemoveSharedPerson() {
        Person person = new Person("Jonas");
        activity.shareWithPerson(person);

        assertTrue(activity.removeSharedPerson(person));
        assertFalse(activity.isSharedWith(person));
        assertTrue(activity.isPrivate());
    }
    @Test
    void testRemoveSharedGroup() {
        Person person = new Person("Jonas");
        Group group = new Group("Swimming Club");
        group.addMember(person);

        activity.shareWithGroup(group);

        assertTrue(activity.removeSharedGroup(group));
        assertFalse(activity.isSharedWith(person));
        assertTrue(activity.isPrivate());
    }
    @Test
    void testRemoveNonexistentSharing() {
        Person person = new Person("Jonas");
        Group group = new Group("Swimming Club");

        assertFalse(activity.removeSharedPerson(person));
        assertFalse(activity.removeSharedGroup(group));
        assertTrue(activity.isPrivate());
    }@Test
    void testRemoveNullSharing() {
        assertThrows(NullPointerException.class,
                () -> activity.removeSharedPerson(null));

        assertThrows(NullPointerException.class,
                () -> activity.removeSharedGroup(null));
    }@Test
    void testRemoveDirectSharingWithRemainingGroupAccess() {
        Person person = new Person("Jonas");
        Group group = new Group("Swimming Club");

        group.addMember(person);

        activity.shareWithPerson(person);
        activity.shareWithGroup(group);

        assertTrue(activity.removeSharedPerson(person));
        assertTrue(activity.isSharedWith(person));
        assertFalse(activity.isPrivate());

        assertTrue(activity.removeSharedGroup(group));
        assertFalse(activity.isSharedWith(person));
        assertTrue(activity.isPrivate());
    }
}
