/**
 * @author Greivin
 */
package Tasks;

import java.time.LocalDate;

public class Task implements Comparable<Task>  {
    private LocalDate date;
    private String task;
    private boolean complete;

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public boolean isComplete() {
        return complete;
    }

    public void setComplete(boolean complete) {
        this.complete = complete;
    }

    public Task(LocalDate date, String task) {
        this.date = date;
        this.task = task;
        this.complete = false;
    }
    
    @Override
    public int compareTo(Task other) {
        int result = date.compareTo(other.date);
        if (result == 0) {
            result = task.compareTo(other.task);
        }
        return result;
    }

    @Override
    public String toString() {
        return date + (complete ? " Completada" : " Incompleta")+ " " + task;
    }
      
}
