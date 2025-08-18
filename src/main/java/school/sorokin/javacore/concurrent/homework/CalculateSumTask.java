package school.sorokin.javacore.concurrent.homework;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class CalculateSumTask implements Callable<Integer> {

    private final List<Integer> integerListl;

    private final String task;

    public CalculateSumTask(List<Integer> integerListl, String task) {
        this.integerListl = new ArrayList<>(integerListl);
        this.task = "task" + task;
    }

    @Override
    public Integer call() throws Exception {
        System.out.println("_____Задача " + this.task + " выполняется_____");
        System.out.println(this.task + " " + Thread.currentThread().getName());
        Thread.sleep(200);
        System.out.println("_____Задача " + this.task + " выполнена_____");
        System.out.println();
        return this.integerListl.stream().reduce(0, Integer::sum);
    }

    public String getTask() {
        return task;
    }
}
