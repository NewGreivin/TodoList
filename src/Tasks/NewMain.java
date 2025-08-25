/**
 * @author Greivin
 */
package Tasks;

import java.time.LocalDate;

public class NewMain {

    public static void main(String[] args) {
        TaskList list = TaskList.getInstance();
        list.add(new Task(LocalDate.of(2025,8,10),"Salir con el perro"));
        list.add(new Task(LocalDate.of(2025,8,10),"Ir al parque"));
        list.add(new Task(LocalDate.of(2025,8,15),"Salir a correr"));
        list.add(new Task(LocalDate.of(2025,8,5),"Almorzar"));
 //       Iterator<Task> it = list.getTasks();
 //       while(it.hasNext()){
 //           Task task = it.next();
 //           System.out.println(task);
 //       }
        FrmTaskList frm = new FrmTaskList();
        frm.setVisible(true);
    }
    
}
