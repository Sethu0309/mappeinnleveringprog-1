package edu.ntnu.register;
import edu.ntnu.model.Activity;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class ActivityRegister {

    private final List<Activity> activities;
    public ActivityRegister() {
        this.activities = new ArrayList<>();
    }

    public void addActivity(Activity activity) {
        Objects.requireNonNull(activity, "Activity cannot be null");
        if (activities.contains(activity)) {
            throw new IllegalArgumentException("Activity is already registered");
        }
        activities.add(activity);
    }
    public boolean removeActivity(Activity activity) {
        Objects.requireNonNull(activity, "Activity cannot be null");
       return activities.remove(activity);
    }
    public List<Activity> getAllActivities(){
        List<Activity> sortedActivities = new ArrayList<>(activities);
        sortedActivities.sort(
                Comparator.comparing(Activity::getRegistrationTime));
        return sortedActivities;
    }

    public List<Activity> findActivitiesByDate(LocalDate date){
        Objects.requireNonNull(date, "Date cannot be null");
        List<Activity> matchingActivities = new ArrayList<>();
        for (Activity activity : activities) {
            if (activity.getRegistrationTime().toLocalDate().equals(date)) {
                matchingActivities.add(activity);
            }
        }
        return matchingActivities;
    }
    public int getActivityCount() {
        return activities.size();
    }

}
