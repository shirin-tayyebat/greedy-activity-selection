package ActivitySelector;

public class PriorityActivity extends Activity {
    private int priority;
    public PriorityActivity(String name, int startTime , int endTime , int priority){
        super(name, startTime, endTime);
        this.priority=priority;
    }

    public int getPriority() {
        return priority;
    }
}
