package ActivitySelector;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter number of activities: ");
        int n= scanner.nextInt();
        scanner.nextLine();
        List<Activity> activities = new ArrayList<>();
        for (int i=0 ; i<n ; i++){

            System.out.println("\nActivity"+(i+1));

            System.out.println("Name: ");
            String name =scanner.nextLine();

            System.out.println("Start time: ");
            int start=scanner.nextInt();

            System.out.println("End time: ");
            int end = scanner.nextInt();
            scanner.nextLine();

            if (end<=start){
                System.out.println("Invalid time!");
                i--;
                continue;
            }
            Activity activity = new Activity(name, start, end);
            activities.add(activity);
        }

        System.out.println("\nAll Activities:");
        for (Activity a : activities) {
            System.out.println(a.getName() + " " + a.getStartTime() + " " + a.getEndTime());
        }

        ActivitySelector selector = new ActivitySelector();
        List<Activity> selectedActivities = selector.selectActivities(activities);

        System.out.println("\nSelected Activities:");
        for (Activity a : selectedActivities) {
            System.out.println(a.getName() + " " + a.getStartTime() + " " + a.getEndTime());
        }

        System.out.println("\nTotal selected: " + selectedActivities.size());
        scanner.close();
    }

}