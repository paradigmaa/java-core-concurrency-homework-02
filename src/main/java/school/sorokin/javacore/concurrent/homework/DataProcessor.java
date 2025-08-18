package school.sorokin.javacore.concurrent.homework;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class DataProcessor {
    private final ExecutorService executorService = Executors.newFixedThreadPool(20);
    private final AtomicInteger activeTasks = new AtomicInteger(0);
    private final AtomicInteger countTasks = new AtomicInteger(1);
    private Map<String, Integer> map = new HashMap<>();
    private final Object object = new Object();

    public void calculate(List<Integer> list) {
        activeTasks.incrementAndGet();
        String nameTasks = String.valueOf(countTasks.getAndIncrement());
        CalculateSumTask calculateSumTask = new CalculateSumTask(list, nameTasks);
        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
            try {
                return calculateSumTask.call();
            } catch (Exception e) {
                throw new RuntimeException("Ошибка");
            } finally {
                activeTasks.decrementAndGet();
            }
        }, executorService);
        future.thenAccept(res -> {
            synchronized (object) {
                map.put(calculateSumTask.getTask(), res);
            }
        });
    }

    ;

    public int getActiveTasks() {
        return activeTasks.get();
    }

    public Optional<Integer> getResult(String name) {
        synchronized (object) {
            if (map.containsKey(name)) {
                return Optional.of(map.get(name));
            }
            return Optional.empty();
        }
    }

    public void shutdown() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
