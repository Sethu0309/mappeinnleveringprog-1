
package edu.ntnu.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class ActivityTest {

    private Activity activity;
    private LocalDateTime registrationTime;

    @BeforeEach
    void setUp() {
        registrationTime = LocalDateTime.of(2026, 12, 6, 19, 0);
        activity = new Activity(
                "Sethu", registrationTime, "Swimming", "2000m freestyle");
    }

    // Positive tests

    @Test
    void constructorStoresCorrectValues() {
        assertEquals("Sethu", activity.getLoggerName());
        assertEquals("Swimming", activity.getTitle());
        assertEquals("2000m freestyle", activity.getDescription());
        assertEquals(registrationTime, activity.getRegistrationTime());
    }

    @Test
    void getLoggerNameReturnsCorrectName() {
        assertEquals("Sethu", activity.getLoggerName());
    }

    @Test
    void getTitleReturnsCorrectTitle() {
        assertEquals("Swimming", activity.getTitle());
    }

    @Test
    void getDescriptionReturnsCorrectDescription() {
        assertEquals("2000m freestyle", activity.getDescription());
    }

    @Test
    void getRegistrationTimeReturnsCorrectTime() {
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

    // Negative constr tests

    @Test
    void constructorRejectsNullLoggerName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Activity(null, registrationTime,
                        "Swimming", "2000m freestyle"));
    }

    @Test
    void constructorRejectsEmptyLoggerName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Activity("", registrationTime,
                        "Swimming", "2000m freestyle"));
    }

    @Test
    void constructorRejectsBlankLoggerName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Activity("   ", registrationTime,
                        "Swimming", "2000m freestyle"));
    }

    @Test
    void constructorRejectsNullTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> new Activity("Sethu", registrationTime,
                        null, "2000m freestyle"));
    }

    @Test
    void constructorRejectsEmptyTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> new Activity("Sethu", registrationTime,
                        "", "2000m freestyle"));
    }

    @Test
    void constructorRejectsBlankTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> new Activity("Sethu", registrationTime,
                        "   ", "2000m freestyle"));
    }

    @Test
    void constructorRejectsNullDescription() {
        assertThrows(IllegalArgumentException.class,
                () -> new Activity("Sethu", registrationTime,
                        "Swimming", null));
    }

    @Test
    void constructorRejectsEmptyDescription() {
        assertThrows(IllegalArgumentException.class,
                () -> new Activity("Sethu", registrationTime,
                        "Swimming", ""));
    }

    @Test
    void constructorRejectsBlankDescription() {
        assertThrows(IllegalArgumentException.class,
                () -> new Activity("Sethu", registrationTime,
                        "Swimming", "   "));
    }

    @Test
    void constructorRejectsNullRegistrationTime() {
        assertThrows(NullPointerException.class,
                () -> new Activity("Sethu", null,
                        "Swimming", "2000m freestyle"));
    }

    // Negative setter tests

    @Test
    void setTitleRejectsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> activity.setTitle(null));
    }

    @Test
    void setTitleRejectsEmptyValue() {
        assertThrows(IllegalArgumentException.class,
                () -> activity.setTitle(""));
    }

    @Test
    void setTitleRejectsBlankValue() {
        assertThrows(IllegalArgumentException.class,
                () -> activity.setTitle("   "));
    }

    @Test
    void setDescriptionRejectsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> activity.setDescription(null));
    }

    @Test
    void setDescriptionRejectsEmptyValue() {
        assertThrows(IllegalArgumentException.class,
                () -> activity.setDescription(""));
    }

    @Test
    void setDescriptionRejectsBlankValue() {
        assertThrows(IllegalArgumentException.class,
                () -> activity.setDescription("   "));
    }

    // Object state  tests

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
}
