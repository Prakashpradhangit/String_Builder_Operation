import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ForkJoinPool;

class FactorialTask extends RecursiveTask<Long> {

    private int n;

    public FactorialTask(int n) {
        this.n = n;
    }

    @Override
    protected Long compute() {

        // Base case
        if (n <= 1) {
            return 1L;
        }

        // Create subtask
        FactorialTask subTask = new FactorialTask(n - 1);

        // Execute subtask asynchronously
        subTask.fork();

        // Combine result
        return n * subTask.join();
    }
}

public class ForkJoinPoolExample {

    public static void main(String[] args) {

        int n = 10;

        ForkJoinPool forkJoinPool = new ForkJoinPool();

        FactorialTask factorialTask = new FactorialTask(n);

        long result = forkJoinPool.invoke(factorialTask);

        System.out.println("Factorial " + n + "! = " + result);
    }
}