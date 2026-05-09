import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Scheduler {

    public void adjustSchedule(List<Task> tasks) {

        // Sort tasks by nearest deadline
        Collections.sort(tasks, new Comparator<Task>() {
            @Override
            public int compare(Task t1, Task t2) {
                return t1.getDeadline().compareTo(t2.getDeadline());
            }
        });

        System.out.println("Tasks arranged according to nearest deadlines.");
    }
}