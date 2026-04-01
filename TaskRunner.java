public class TaskRunner implements Runnable {

    private Task task;

    public TaskRunner(Task task) { this.task = task; }

    @Override
    public void run() {
        try {
            task.setStatus(TaskStatus.RUNNING);
            System.out.println("Task " + task.getTaskId() + " started: " + task.getTaskName());
            Thread.sleep(2000); 
            task.setStatus(TaskStatus.COMPLETED);
            System.out.println("Task " + task.getTaskId() + " completed: " + task.getTaskName());
        } catch (InterruptedException e) {
            task.setStatus(TaskStatus.FAILED);
            Thread.currentThread().interrupt();
        }
    }
}