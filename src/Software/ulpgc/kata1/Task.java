package Software.ulpgc.kata1;


import java.time.LocalDate;

public class Task {
    private final String description;
    private TaskStatus status;
    private LocalDate dateStart;
    private LocalDate dateEnd;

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

    public void setDateStart(LocalDate dateStart) {
        this.dateStart = dateStart;
    }

    public void setDateEnd(LocalDate dateEnd) {
        this.dateEnd = dateEnd;
    }

    public long getTaskDuration(){
        return this.dateEnd.toEpochDay() - this.dateStart.toEpochDay() ;
    }

    @Override
    public String toString() {
        return "Task{" +
                "dateStart=" + dateStart +
                ", dateEnd=" + dateEnd +
                '}';
    }

    public LocalDate getDateStart() {
        return dateStart;
    }

    public LocalDate getDateEnd() {
        return dateEnd;
    }


}
