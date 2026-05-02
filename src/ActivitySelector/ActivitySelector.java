package ActivitySelector;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ActivitySelector {

    public List<Activity> selectActivities(List<Activity> activities) {

        List<Activity> selectedActivities = new ArrayList<>();

        if (activities.isEmpty()) {
            return selectedActivities;
        }

        activities.sort(Comparator.comparingInt(Activity::getEndTime));

        Activity first = activities.get(0);
        selectedActivities.add(first);
        int currentEndTime = first.getEndTime();

        for (int i = 1; i < activities.size(); i++) {
            Activity activity = activities.get(i);

            if (activity.getStartTime() >= currentEndTime) {
                selectedActivities.add(activity);
                currentEndTime = activity.getEndTime();
            }
        }

        return selectedActivities;
    }
}