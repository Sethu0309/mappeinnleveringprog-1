package edu.ntnu.ui;

import edu.ntnu.model.Activity;
import edu.ntnu.model.Group;
import edu.ntnu.model.Person;
import edu.ntnu.register.ActivityRegister;
import edu.ntnu.register.GroupRegister;
import edu.ntnu.register.PersonRegister;
import java.time.LocalDateTime;

/**
 * Provides sample data for demonstration and testing.
 */
public class SampleData {
    private SampleData() {
    }

    /**
     * Populates the supplied registers with sample data.
     *
     * @param activityRegister the activity register
     * @param personRegister the person register
     * @param groupRegister the group register
     */
    public static void initialize(
            ActivityRegister activityRegister,
            PersonRegister personRegister,
            GroupRegister groupRegister) {

            Person sethu = new Person("Sethu");
            Person jonas = new Person("Jonas");
            Person per = new Person("Per");
            Person astrid = new Person("Astrid");

            Group swimmingClub = new Group("Swimming Club");
            Group fitnessClub = new Group("Fitness Club");

            personRegister.addPerson(sethu);
            personRegister.addPerson(jonas);
            personRegister.addPerson(per);
            personRegister.addPerson(astrid);

            swimmingClub.addMember(sethu);
            swimmingClub.addMember(jonas);

            fitnessClub.addMember(per);
            fitnessClub.addMember(astrid);
            fitnessClub.addMember(sethu);

            groupRegister.addGroup(swimmingClub);
            groupRegister.addGroup(fitnessClub);

            Activity activity1 = new Activity(
                    sethu,
                    LocalDateTime.now(),
                    "Swimming",
                    "2000m freestyle"
            );

            Activity activity2 = new Activity(
                    jonas,
                    LocalDateTime.now().minusDays(2),
                    "Running",
                    "200m run outdoor"
            );

            Activity activity3 = new Activity(
                    per,
                    LocalDateTime.now().minusDays(1),
                    "Lifting",
                    "Chest and triceps workout"
            );

            Activity activity4 = new Activity(
                    astrid,
                    LocalDateTime.now(),
                    "Treadmill",
                    "10km incline walk"
            );

            activityRegister.addActivity(activity1);
            activityRegister.addActivity(activity2);
            activityRegister.addActivity(activity3);
            activityRegister.addActivity(activity4);

            activity1.shareWithPerson(jonas);
            activity2.shareWithGroup(fitnessClub);
            activity3.shareWithGroup(swimmingClub);
        }






}