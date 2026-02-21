import java.util.LinkedList;
import java.util.Queue;

// Custom BlockingQueue
class BlockingQueue<T> {

    private Queue<T> queue;
    private int capacity;

    public BlockingQueue(int capacity) {
        this.capacity = capacity;
        this.queue = new LinkedList<>();
    }

    // Producer method
    public synchronized void enqueue(T element) throws InterruptedException {

        while (queue.size() == capacity) {
            System.out.println(Thread.currentThread().getName() + " waiting, Queue Full");
            wait();
        }

        queue.add(element);

        System.out.println(Thread.currentThread().getName() +
                " produced: " + element +
                " | size: " + queue.size());

        notifyAll();
    }

    // Consumer method
    public synchronized T dequeue() throws InterruptedException {

        while (queue.isEmpty()) {
            System.out.println(Thread.currentThread().getName() + " waiting, Queue Empty");
            wait();
        }

        T element = queue.remove();

        System.out.println(Thread.currentThread().getName() +
                " consumed: " + element +
                " | size: " + queue.size());

        notifyAll();

        return element;
    }

    // Size method
    public synchronized int size() {
        return queue.size();
    }
}


// Demo with Producer and Consumer threads
public class CustomBlockingQueueDemo {

    public static void main(String[] args) {

        BlockingQueue<Integer> queue = new BlockingQueue<>(3);

        // Producer Thread
        Runnable producer = () -> {

            int value = 1;

            while (true) {

                try {

                    queue.enqueue(value);

                    value++;

                    Thread.sleep(1000);

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

            }

        };


        // Consumer Thread
        Runnable consumer = () -> {

            while (true) {

                try {

                    queue.dequeue();

                    Thread.sleep(2000);

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

            }

        };


        // Creating multiple threads (Thread Pool style)

        Thread producer1 = new Thread(producer, "Producer-1");
        Thread producer2 = new Thread(producer, "Producer-2");

        Thread consumer1 = new Thread(consumer, "Consumer-1");
        Thread consumer2 = new Thread(consumer, "Consumer-2");


        producer1.start();
        producer2.start();

        consumer1.start();
        consumer2.start();

    }
}