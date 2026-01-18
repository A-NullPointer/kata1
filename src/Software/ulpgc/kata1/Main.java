package Software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    static void main() {
        Task task1 = new Task("Kata 1");
        Task task2 = new Task("Kata 2");
        Task task3 = new Task("Kata 3");
        Task task4 = new Task("Kata 4");
        Task task5 = new Task("Kata 5");
        Task task6 = new Task("Kata 6");
        Task task7 = new Task("Kata 7");

        System.out.println(task1);

        task1.setDateStart(LocalDate.of(2025,10,3));
        task1.setDateEnd(LocalDate.of(2025,10,4));

        System.out.println(task1.getTaskDuration());

        task1.setTaskStatus(TaskStatus.FINISHED);

        System.out.println(task1);
    }
}
