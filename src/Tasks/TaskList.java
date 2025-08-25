/**
 * @author Greivin
 */
package Tasks;

import java.util.Iterator;
import java.util.TreeSet;

public class TaskList {
    private TreeSet<Task> list;
    private static TaskList instance;//Se crea una propia instancia
    
    public static TaskList getInstance() {
        if (instance == null) {
            instance = new TaskList();
        }
        return instance;
    }
    
    private TaskList() {
        this.list = new TreeSet<>();
    }
    
    public boolean add(Task task) {
        list.add(task);
        return true;
    }
    
    public boolean completarTask(String taskString) {
        for (Task task : list) {
         if (task.toString().equals(taskString)) {
             task.setComplete(true);
             return true;
          }
      }
       return false;
}

    public Iterator<Task> getTasks() {
        return list.iterator();
    }
    
    public boolean delete(Task task) {
        list.remove(task);
        return true;
    
}
}
