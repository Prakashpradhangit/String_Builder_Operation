import java.util.concurrent.*;
import java.util.*;

public class ComplexTaskExecutor {

    private final int numberOfTasks;

    public ComplexTaskExecutor(int numberOfTasks) {
        if (numberOfTasks <= 0) {
            throw new IllegalArgumentException("numberOfTasks must be greater than 0");
        }
        this.numberOfTasks = numberOfTasks;

    }

    public void executeTasks() {

        ExecutorService executorService =
                Executors.newFixedThreadPool(numberOfTasks);

        List<ComplexTask> tasks = new ArrayList<>();

        CyclicBarrier barrier = new CyclicBarrier(numberOfTasks, () -> {

            System.out.println("\nAll tasks finished. Combining results...");

            int total = 0;

            for (ComplexTask task : tasks) {

                total += task.getResult();

            }

            System.out.println("Final Combined Result = " + total + "\n");

        });

        for (int i = 1; i <= numberOfTasks; i++) {

            ComplexTask task = new ComplexTask(i);

            tasks.add(task);

            executorService.submit(() -> {

                task.execute();

                try {

                    barrier.await();

                } catch (InterruptedException | BrokenBarrierException e) {

                    Thread.currentThread().interrupt();

                }

            });

        }

        executorService.shutdown();

        try {

            executorService.awaitTermination(10, TimeUnit.SECONDS);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }

    }

}
