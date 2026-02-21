import java.util.Random;

public class ComplexTask {

    private int taskId;
    private int result;

    public ComplexTask(int taskId) {
        this.taskId = taskId;
    }

    public void execute() {

        try {

            System.out.println(Thread.currentThread().getName()
                    + " executing Task " + taskId);

            // Simulate complex work
            Thread.sleep(1000 + new Random().nextInt(2000));

            result = taskId * 10;

            System.out.println(Thread.currentThread().getName()
                    + " finished Task " + taskId
                    + " Result = " + result);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }
    }

    public int getResult() {
        return result;
    }

}