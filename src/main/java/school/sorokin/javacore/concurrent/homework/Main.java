package school.sorokin.javacore.concurrent.homework;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            a.add(i);
        }
        DataProcessor dataProcessor = new DataProcessor();
        for (int i = 1; i <= 100; i++) {
            dataProcessor.calculate(a);
        }
        while (true) {
            System.out.println("active:" + dataProcessor.getActiveTasks());

            if (dataProcessor.getActiveTasks() == 0) {
                System.out.println("Задачи завершены");
                break;
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        for(int i = 1; i <= 100; i++){
            Optional<Integer>result = dataProcessor.getResult("task" + i);
            System.out.println("Добавлена в Мапу " + "task" + i + ":" + result.get());
        }
        dataProcessor.shutdown();
    }
}
