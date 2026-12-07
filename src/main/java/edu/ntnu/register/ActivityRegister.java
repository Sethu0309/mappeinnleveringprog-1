package edu.ntnu.register;

import edu.ntnu.model.Activity;
import edu.ntnu.model.Person;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages a collection of registered activities.
 *
 * <p>Uses an ArrayList to support dynamic storageand iteration
 *
 * <p> internal collection are protected by returning separate
 * lists so that the original collection will not get exposed.
 * Null activities and duplicate activity instances are made so that theyy get rejected.
 */
public class ActivityRegister {

    private final List<Activity> activities;

    /**
     * Creates an empty activity register.
     */
    public ActivityRegister() {
        this.activities = new ArrayList<>();
    }

    /**
     * Adds an activity to the register.
     *
     * @param activity the activity to register
     * @throws IllegalArgumentException if the activity is already registered
     */
    public void addActivity(Activity activity) {
        Objects.requireNonNull(activity, "Activity cannot be null");
        if (activities.contains(activity)) {
            throw new IllegalArgumentException("Activity is already registered");
        }
        activities.add(activity);
    }

    /**
     * Removes an activity from the register.
     *
     * @param activity the activity to remove
     * @return true if the activity was removed, otherwise false
     * @throws NullPointerException if the activity is null
     */
    public boolean removeActivity(Activity activity) {
        Objects.requireNonNull(activity, "Activity cannot be null");
        return activities.remove(activity);
    }

    /**
     * Returns a copy of the registered activities sorted by
     *
     * @return a  sorted list of activities
     */
    public List<Activity> getAllActivities() {
        List<Activity> sortedActivities = new ArrayList<>(activities);
        sortedActivities.sort(
                Comparator.comparing(Activity::getRegistrationTime));
        return sortedActivities;
    }

    /**
     * Finds all activities registered on the specified date.
     *
     * @param date registration date to search for
     * @return list of matching activities, or an empty list
     * @throws NullPointerException if the date is null
     */
    public List<Activity> findActivitiesByDate(LocalDate date) {
        Objects.requireNonNull(date, "Date cannot be null");
        List<Activity> matchingActivities = new ArrayList<>();
        for (Activity activity : getAllActivities()) {
            if (activity.getRegistrationTime().toLocalDate().equals(date)) {
                matchingActivities.add(activity);
            }
        }
        return matchingActivities;
    }

    /**
     * Returns the number of registered activities.
     *
     * @return the number of activities in the register
     */
    public int getActivityCount() {
        return activities.size();
    }

    /**
     * Finds activities registered within the specified date range.
     * Both the start and end dates are included.
     *
     * @param startDate the first date in the range
     * @param endDate   the last date in the range
     * @return a list of matching activities in chronological order
     * @throws NullPointerException     if either date is null
     * @throws IllegalArgumentException if the start date is after the end date
     */
    public List<Activity> findActivitiesByDateRange(
            LocalDate startDate, LocalDate endDate) {
        Objects.requireNonNull(startDate, "Start date cannot be null");
        Objects.requireNonNull(endDate, "End date cannot be null");

        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date cannot be after end date");
        }

        List<Activity> matchingActivities = new ArrayList<>();
        for (Activity activity : getAllActivities()) {
            LocalDate activityDate = activity.getRegistrationTime().toLocalDate();

            if (!activityDate.isBefore(startDate)
                    && !activityDate.isAfter(endDate)) {
                matchingActivities.add(activity);
            }
        }
        return matchingActivities;
    }

    /**
     * Finds activities registered by the specified person.
     *
     * @param logger the person whose activities are searched
     * @return a list of matching activities in chronological order
     * @throws NullPointerException if the logger is null
     */
    public List<Activity> findActivitiesByLogger(Person logger) {
        Objects.requireNonNull(logger, "Logger cannot be null");
        List<Activity> matchingActivities = new ArrayList<>();
        for (Activity activity : getAllActivities()) {
            if (activity.getLogger().equals(logger)) {
                matchingActivities.add(activity);
            }
        }
        return matchingActivities;
    }

    /**
     * Searches activity titles and descriptions for a keyword.
     * The search is case-insensitive.
     *
     * @param keyword the text to search for
     * @return a list of matching activities in chronological order
     * @throws IllegalArgumentException if the keyword is null or blank
     */
    public List<Activity> findActivitiesByKeyword(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException("Keyword cannot be null or blank");
        }
        String searchTerm = keyword.trim().toLowerCase();
        List<Activity> matchingActivities = new ArrayList<>();
        for (Activity activity : getAllActivities()) {
            if (activity.getTitle().toLowerCase().contains(searchTerm)
                    || activity.getDescription().toLowerCase().contains(searchTerm)) {
                matchingActivities.add(activity);
            }
        }
        return matchingActivities;
    }

    /**
     * Finds activities shared directly with a person or
     * through group membership.
     *
     * @param person the person to search for
     * @return a list of matching activities in chronological order
     * @throws NullPointerException if the person is null
     */
    public List<Activity> findActivitiesSharedWith(Person person) {
        Objects.requireNonNull(person, "Person cannot be null");
        List<Activity> matchingActivities = new ArrayList<>();
        for (Activity activity : getAllActivities()) {
            if (activity.isSharedWith(person)) {
                matchingActivities.add(activity);
            }
        }
        return matchingActivities;
    }

    /**
     * Calculates the number of activities registered by each logger.
     *
     * @return a map containing loggers and their activity counts
     */
    public Map<Person, Integer> getActivityCountPerPerson() {
        Map<Person, Integer> activityCounts = new HashMap<>();
        for (Activity activity : activities) {
            Person logger = activity.getLogger();

            activityCounts.put(logger,
                    activityCounts.getOrDefault(logger, 0) + 1);
        }
        return activityCounts;
    }

    /**
     * Returns all private activities in chronological order.
     *
     * @return a list of private activities
     */
    public List<Activity> findPrivateActivities() {
        List<Activity> result = new ArrayList<>();

        for (Activity activity : getAllActivities()) {
            if (activity.isPrivate()) {
                result.add(activity);
            }
        }

        return result;
    }

    /**
     * Returns all shared activities in chronological order.
     *
     * @return a list of shared activities
     */
    public List<Activity> findSharedActivities() {
        List<Activity> result = new ArrayList<>();

        for (Activity activity : getAllActivities()) {
            if (!activity.isPrivate()) {
                result.add(activity);
            }
        }

        return result;
    }
}
