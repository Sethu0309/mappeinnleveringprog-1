
package edu.ntnu.register;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.ntnu.model.Activity;
import edu.ntnu.model.Person;
import edu.ntnu.model.Group;
import java.util.Map;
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

    // Advanced searching and statistics tests

    @Test
    void findActivitiesWithinDateRange() {
        register.addActivity(activity3);
        register.addActivity(activity1);
        register.addActivity(activity2);

        List<Activity> result = register.findActivitiesByDateRange(
                LocalDate.of(2026, 12, 4),
                LocalDate.of(2026, 12, 6));

        assertEquals(List.of(activity2, activity1, activity3), result);
    }

    @Test
    void dateRangeExcludesActivitiesOutsideRange() {
        register.addActivity(activity1);
        register.addActivity(activity2);
        register.addActivity(activity3);

        List<Activity> result = register.findActivitiesByDateRange(
                LocalDate.of(2026, 12, 5),
                LocalDate.of(2026, 12, 6));

        assertEquals(List.of(activity1, activity3), result);
    }

    @Test
    void invalidDateRangeThrowsException() {
        LocalDate date = LocalDate.of(2026, 12, 6);

        assertThrows(IllegalArgumentException.class,
                () -> register.findActivitiesByDateRange(
                        date, date.minusDays(1)));

        assertThrows(NullPointerException.class,
                () -> register.findActivitiesByDateRange(null, date));

        assertThrows(NullPointerException.class,
                () -> register.findActivitiesByDateRange(date, null));
    }

    @Test
    void findActivitiesByLogger() {
        register.addActivity(activity1);
        register.addActivity(activity2);
        register.addActivity(activity3);

        assertEquals(List.of(activity1),
                register.findActivitiesByLogger(activity1.getLogger()));

        assertTrue(register.findActivitiesByLogger(
                new Person("Unknown")).isEmpty());

        assertThrows(NullPointerException.class,
                () -> register.findActivitiesByLogger(null));
    }

    @Test
    void findActivitiesByKeyword() {
        register.addActivity(activity1);
        register.addActivity(activity2);
        register.addActivity(activity3);

        assertEquals(List.of(activity1),
                register.findActivitiesByKeyword("Swimming"));

        assertEquals(List.of(activity1),
                register.findActivitiesByKeyword("freestyle"));

        assertTrue(register.findActivitiesByKeyword("Football").isEmpty());
    }

    @Test
    void invalidKeywordThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> register.findActivitiesByKeyword(null));

        assertThrows(IllegalArgumentException.class,
                () -> register.findActivitiesByKeyword(""));

        assertThrows(IllegalArgumentException.class,
                () -> register.findActivitiesByKeyword("   "));
    }

    @Test
    void findActivitiesSharedWithPerson() {
        Person recipient = new Person("Per");
        Group group = new Group("Swimming Club");

        group.addMember(recipient);

        activity1.shareWithPerson(recipient);
        activity2.shareWithGroup(group);

        register.addActivity(activity1);
        register.addActivity(activity2);
        register.addActivity(activity3);

        assertEquals(List.of(activity2, activity1),
                register.findActivitiesSharedWith(recipient));

        assertThrows(NullPointerException.class,
                () -> register.findActivitiesSharedWith(null));
    }

    @Test
    void activityStatisticsCountActivitiesPerPerson() {
        Person logger = activity1.getLogger();

        Activity extraActivity = new Activity(
                logger,
                LocalDateTime.of(2026, 12, 7, 12, 0),
                "Running",
                "10km outdoor run");

        register.addActivity(activity1);
        register.addActivity(activity2);
        register.addActivity(extraActivity);

        Map<Person, Integer> counts =
                register.getActivityCountPerPerson();

        assertEquals(2, counts.get(logger));
        assertEquals(1, counts.get(activity2.getLogger()));
        assertEquals(2, counts.size());
    }

    @Test
    void statisticsReflectActivityRemoval() {
        register.addActivity(activity1);
        register.removeActivity(activity1);

        assertTrue(register.getActivityCountPerPerson().isEmpty());
    }
    @Test
    void testFindPrivateActivities() {
        activity2.shareWithPerson(new Person("Test Person"));

        register.addActivity(activity3);
        register.addActivity(activity2);
        register.addActivity(activity1);

        List<Activity> result =
                register.findPrivateActivities();

        assertEquals(List.of(activity1, activity3), result);
    }
    @Test
    void testFindSharedActivities() {
        activity1.shareWithPerson(new Person("Test Person"));
        activity2.shareWithGroup(new Group("Swimming Club"));

        register.addActivity(activity1);
        register.addActivity(activity3);
        register.addActivity(activity2);

        List<Activity> result =
                register.findSharedActivities();

        assertEquals(List.of(activity2, activity1), result);
    }
    @Test
    void testVisibilityFilteringEmptyRegister() {
        assertTrue(register.findPrivateActivities().isEmpty());
        assertTrue(register.findSharedActivities().isEmpty());
    }
    @Test
    void testVisibilityFilteringAfterSharingRemoval() {
        Person person = new Person("Test Person");

        register.addActivity(activity1);
        activity1.shareWithPerson(person);

        assertTrue(register.findPrivateActivities().isEmpty());
        assertEquals(List.of(activity1),
                register.findSharedActivities());

        activity1.removeSharedPerson(person);

        assertEquals(List.of(activity1),
                register.findPrivateActivities());
        assertTrue(register.findSharedActivities().isEmpty());
    }

}
