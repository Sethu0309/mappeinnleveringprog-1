package edu.ntnu.register;
import edu.ntnu.model.Activity;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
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
    public List<Activity> getAllActivities(){
        List<Activity> sortedActivities = new ArrayList<>(activities);
        sortedActivities.sort(
                Comparator.comparing(Activity::getRegistrationTime));
        return sortedActivities;
    }
    /**
     * Finds all activities registered on the specified date.
     *
     * @param date  registration date to search for
     * @return  list of matching activities, or an empty list
     * @throws NullPointerException if the date is null
     */
    public List<Activity> findActivitiesByDate(LocalDate date){
        Objects.requireNonNull(date, "Date cannot be null");
        List<Activity> matchingActivities = new ArrayList<>();
        for (Activity activity : getAllActivities()){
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

}
