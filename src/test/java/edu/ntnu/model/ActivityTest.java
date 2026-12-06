
package edu.ntnu.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
}
