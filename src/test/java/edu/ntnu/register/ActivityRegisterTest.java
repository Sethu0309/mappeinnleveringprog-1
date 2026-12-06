
package edu.ntnu.register;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.ntnu.model.Activity;
import edu.ntnu.model.Person;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests activity registration, removal, sorting,
 * searching and input validation.
 *
 */
class ActivityRegisterTest {

    private ActivityRegister register;
    private Activity activity1;
    private Activity activity2;
    private Activity activity3;

    @BeforeEach
    void setUp() {
        register = new ActivityRegister();

        activity1 = new Activity(
                new Person("Sethu"),
                LocalDateTime.of(2026, 12, 6, 10, 0),
                "Swimming",
                "2000m freestyle");

        activity2 = new Activity(
                new Person("Jonas"),
                LocalDateTime.of(2026, 12, 4, 12, 0),
                "Running",
                "5km outdoor run");

        activity3 = new Activity(
                new Person("Astrid"),
                LocalDateTime.of(2026, 12, 6, 15, 0),
                "Hiking",
                "Mountain hike");
    }

    // Registration tests

    @Test
    void newRegisterIsEmpty() {
        assertTrue(register.getAllActivities().isEmpty());
        assertEquals(0, register.getActivityCount());
    }

    @Test
    void addActivityRegistersActivity() {
        register.addActivity(activity1);

        assertEquals(1, register.getActivityCount());
        assertTrue(register.getAllActivities().contains(activity1));
    }

    @Test
    void addNullActivityThrowsException() {
        assertThrows(NullPointerException.class,
                () -> register.addActivity(null));

        assertEquals(0, register.getActivityCount());
    }

    @Test
    void addDuplicateActivityThrowsException() {
        register.addActivity(activity1);

        assertThrows(IllegalArgumentException.class,
                () -> register.addActivity(activity1));

        assertEquals(1, register.getActivityCount());
    }

    @Test
    void addDistinctActivitiesWithIdenticalInformation() {
        Activity duplicateInformation = new Activity(
                activity1.getLogger(),
                activity1.getRegistrationTime(),
                activity1.getTitle(),
                activity1.getDescription());

        register.addActivity(activity1);
        register.addActivity(duplicateInformation);

        assertEquals(2, register.getActivityCount());
    }

    // Removal tests

    @Test
    void removeExistingActivity() {
        register.addActivity(activity1);
        register.addActivity(activity2);

        assertTrue(register.removeActivity(activity1));
        assertEquals(1, register.getActivityCount());
        assertFalse(register.getAllActivities().contains(activity1));
        assertTrue(register.getAllActivities().contains(activity2));
    }

    @Test
    void removeUnregisteredActivityReturnsFalse() {
        register.addActivity(activity1);

        assertFalse(register.removeActivity(activity2));
        assertEquals(1, register.getActivityCount());
    }

    @Test
    void removeNullActivityThrowsException() {
        assertThrows(NullPointerException.class,
                () -> register.removeActivity(null));
    }

    // Sorting and encapsulation tests

    @Test
    void getAllActivitiesReturnsChronologicalOrder() {
        register.addActivity(activity3);
        register.addActivity(activity1);
        register.addActivity(activity2);

        assertEquals(
                List.of(activity2, activity1, activity3),
                register.getAllActivities());
    }

    @Test
    void getAllActivitiesReturnsDefensiveCopy() {
        register.addActivity(activity1);
        register.addActivity(activity2);

        register.getAllActivities().clear();

        assertEquals(2, register.getActivityCount());
    }

    // Date search tests

    @Test
    void findActivitiesByDateReturnsMatchingActivities() {
        register.addActivity(activity1);
        register.addActivity(activity2);
        register.addActivity(activity3);

        List<Activity> result =
                register.findActivitiesByDate(LocalDate.of(2026, 12, 6));

        assertEquals(2, result.size());
        assertTrue(result.contains(activity1));
        assertTrue(result.contains(activity3));
        assertFalse(result.contains(activity2));
    }

    @Test
    void findActivitiesByDateReturnsEmptyListWhenNoMatch() {
        register.addActivity(activity1);

        assertTrue(register.findActivitiesByDate(
                LocalDate.of(2026, 12, 1)).isEmpty());
    }

    @Test
    void findActivitiesByNullDateThrowsException() {
        assertThrows(NullPointerException.class,
                () -> register.findActivitiesByDate(null));
    }
}
