package gr.portfolio.tasks;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class TaskBean implements Serializable {

    public static class Task implements Serializable {
        private final String title;
        private final LocalDate due;
        private boolean done;

        Task(String title, LocalDate due) {
            this.title = title;
            this.due = due;
        }
        public String getTitle() { return title; }
        public LocalDate getDue() { return due; }
        public boolean isDone() { return done; }
        public void setDone(boolean done) { this.done = done; }
    }

    private final List<Task> tasks = new ArrayList<>();
    private String title;
    private LocalDate due;

    public void add() {
        tasks.add(new Task(title.trim(), due));
        title = null;
        due = null;
    }

    public void remove(Task task) { tasks.remove(task); }

    public List<Task> getTasks() { return tasks; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public LocalDate getDue() { return due; }
    public void setDue(LocalDate due) { this.due = due; }
}
