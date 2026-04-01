public class Task {

    private int        taskId;
    private String     taskName;
    private String     taskDescription;
    private TaskStatus status;
    private User       assignedUser;

    public Task(int taskId, String taskName,
               String taskDescription, User assignedUser) {
        this.taskId          = taskId;
        this.taskName        = taskName;
        this.taskDescription = taskDescription;
        this.assignedUser    = assignedUser;
        this.status          = TaskStatus.PENDING;
    }

    public int        getTaskId()          { return taskId; }
    public String     getTaskName()        { return taskName; }
    public String     getTaskDescription() { return taskDescription; }
    public TaskStatus getStatus()          { return status; }
    public User       getAssignedUser()    { return assignedUser; }
    public void       setStatus(TaskStatus s) { this.status = s; }

    @Override
    public String toString() {
        return "Task{id=" + taskId + ", name='" + taskName +
               "', status=" + status + ", user=" + assignedUser.getName() + "}";
    }
}