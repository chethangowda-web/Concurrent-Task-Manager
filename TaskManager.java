import java.util.HashMap;
import java.util.Map;

public class TaskManager {

    private Map<Integer, Task> taskMap = new HashMap<>();

    public void addTask(Task task) {
        taskMap.put(task.getTaskId(), task);
        System.out.println("Task added: " + task.getTaskName());
    }

    public Task getTask(int id) throws TaskNotFoundException {
        Task t = taskMap.get(id);
        if (t == null) throw new TaskNotFoundException("Not found: " + id);
        return t;
    }

    public void removeTask(int id) throws TaskNotFoundException {
        if (!taskMap.containsKey(id))
            throw new TaskNotFoundException("Cannot remove: " + id);
        taskMap.remove(id);
    }

    public void executeTask(int id) throws TaskNotFoundException {
        Task task = getTask(id);
        new Thread(new TaskRunner(task)).start();
    }

    public void listAllTasks() {
        System.out.println("--- All Tasks ---");
        for (Task t : taskMap.values()) System.out.println(t);
        System.out.println("---");
    }
}