package Software.ulpgc.kata1;


public class Task {
    private final String description;
    private TaskStatus status;

    public Task(String description) {
        this.description = description;
        this.status = TaskStatus.NOT_STARTED;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getTaskStatus() {
        return status;
    }
    
    public void setTaskStatus(TaskStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Task{" +
                "description='" + description + '\'' +
                ", TaskStatus=" + status +
                '}';
    }
}
