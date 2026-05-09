//task.java
import java.time.LocalDate;

public class Task {
    private String title;
    private LocalDate deadline;
    private boolean completed;

    public Task(String title, LocalDate deadline) {
        this.title = title;
        this.deadline = deadline;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    @Override
    public String toString() {
        return title + " | Deadline: " + deadline +
                       " | Completed: " + completed;
    }
}