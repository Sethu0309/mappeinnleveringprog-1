
package edu.ntnu.register;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.ntnu.model.Activity;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the ActivityRegister class.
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
                "Sethu",
                LocalDateTime.of(2026, 12, 6, 10, 0),
                "Swimming",
                "2000m freestyle");

        activity2 = new Activity(
                "Jonas",
                LocalDateTime.of(2026, 12, 4, 12, 0),
                "Running",
                "5km outdoor run");

        activity3 = new Activity(
                "Astrid",
                LocalDateTime.of(2026, 12, 6, 15, 0),
                "Treadmill",
                "10km walk incline");
    }

    // Constructor tests

    @Test
    void newRegisterIsEmpty() {
        assertTrue(register.getAllActivities().isEmpty());
        assertEquals(0, register.getActivityCount());
    }

    // Add activity tests

    @Test
    void addActivityRegistersActivity() {
        register.addActivity(activity1);

        assertEquals(1, register.getActivityCount());
        assertTrue(register.getAllActivities().contains(activity1));
    }

    @Test
    void addMultipleActivities() {
        register.addActivity(activity1);
        register.addActivity(activity2);
        register.addActivity(activity3);

        assertEquals(3, register.getActivityCount());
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
                activity1.getLoggerName(),
                activity1.getRegistrationTime(),
                activity1.getTitle(),
                activity1.getDescription());

        register.addActivity(activity1);
        register.addActivity(duplicateInformation);

        assertEquals(2, register.getActivityCount());
    }

    // Remove activity tests

    @Test
    void removeExistingActivityReturnsTrue() {
        register.addActivity(activity1);

        assertTrue(register.removeActivity(activity1));
        assertEquals(0, register.getActivityCount());
    }

    @Test
    void removeUnregisteredActivityReturnsFalse() {
        register.addActivity(activity1);

        assertFalse(register.removeActivity(activity2));
        assertEquals(1, register.getActivityCount());
    }

    @Test
    void removeActivityFromEmptyRegister() {
        assertFalse(register.removeActivity(activity1));
    }

    @Test
    void removeNullActivityThrowsException() {
        assertThrows(NullPointerException.class,
                () -> register.removeActivity(null));
    }

    @Test
    void removeActivityDoesNotRemoveOtherActivities() {
        register.addActivity(activity1);
        register.addActivity(activity2);

        register.removeActivity(activity1);

        assertEquals(1, register.getActivityCount());
        assertTrue(register.getAllActivities().contains(activity2));
        assertFalse(register.getAllActivities().contains(activity1));
    }

    // Retrieval and sorting tests

    @Test
    void getAllActivitiesReturnsAllRegisteredActivities() {
        register.addActivity(activity1);
        register.addActivity(activity2);
        register.addActivity(activity3);

        List<Activity> result = register.getAllActivities();

        assertEquals(3, result.size());
        assertTrue(result.contains(activity1));
        assertTrue(result.contains(activity2));
        assertTrue(result.contains(activity3));
    }

    @Test
    void getAllActivitiesReturnsChronologicalOrder() {
        register.addActivity(activity3);
        register.addActivity(activity1);
        register.addActivity(activity2);

        List<Activity> result = register.getAllActivities();

        assertEquals(activity2, result.get(0));
        assertEquals(activity1, result.get(1));
        assertEquals(activity3, result.get(2));
    }

    @Test
    void getAllActivitiesReturnsDefensiveCopy() {
        register.addActivity(activity1);
        register.addActivity(activity2);

        List<Activity> result = register.getAllActivities();
        result.clear();

        assertEquals(2, register.getActivityCount());
    }

    @Test
    void modifyingReturnedListDoesNotRegisterNewActivity() {
        register.addActivity(activity1);

        List<Activity> result = register.getAllActivities();
        result.add(activity2);

        assertEquals(1, register.getActivityCount());
        assertFalse(register.getAllActivities().contains(activity2));
    }

    // Date search tests

    @Test
    void findActivitiesByDateReturnsMatchingActivity() {
        register.addActivity(activity1);
        register.addActivity(activity2);

        List<Activity> result =
                register.findActivitiesByDate(LocalDate.of(2026, 12, 4));

        assertEquals(1, result.size());
        assertEquals(activity2, result.get(0));
    }

    @Test
    void findActivitiesByDateReturnsMultipleMatches() {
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

        List<Activity> result =
                register.findActivitiesByDate(LocalDate.of(2026, 12, 1));

        assertTrue(result.isEmpty());
    }

    @Test
    void findActivitiesByDateOnEmptyRegister() {
        List<Activity> result =
                register.findActivitiesByDate(LocalDate.of(2026, 12, 6));

        assertTrue(result.isEmpty());
    }

    @Test
    void findActivitiesByNullDateThrowsException() {
        assertThrows(NullPointerException.class,
                () -> register.findActivitiesByDate(null));
    }

    @Test
    void modifyingSearchResultsDoesNotChangeRegister() {
        register.addActivity(activity1);
        register.addActivity(activity3);

        List<Activity> result =
                register.findActivitiesByDate(LocalDate.of(2026, 12, 6));

        result.clear();

        assertEquals(2, register.getActivityCount());
    }

    // Activity count tests

    @Test
    void getActivityCountAfterAddingActivities() {
        register.addActivity(activity1);
        register.addActivity(activity2);

        assertEquals(2, register.getActivityCount());
    }

    @Test
    void getActivityCountAfterRemovingActivity() {
        register.addActivity(activity1);
        register.addActivity(activity2);

        register.removeActivity(activity1);

        assertEquals(1, register.getActivityCount());
    }

    @Test
    void getActivityCountAfterRemovingAllActivities() {
        register.addActivity(activity1);
        register.addActivity(activity2);

        register.removeActivity(activity1);
        register.removeActivity(activity2);

        assertEquals(0, register.getActivityCount());
    }
}
