package TASK4;

import java.util.concurrent.ConcurrentLinkedQueue;

public class QueueMain {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentLinkedQueue<String> requestQueue = new ConcurrentLinkedQueue<>();

        // Two threads add registration requests to the queue (10 in total)
        Thread t1 = new Thread(new RegistrationQueueTask(requestQueue, 1, 5), "RegThread-1");
        Thread t2 = new Thread(new RegistrationQueueTask(requestQueue, 6, 10), "RegThread-2");

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("\nTotal requests in queue: " + requestQueue.size());

        // 1. Display the first request waiting to be processed (peek does not remove it)
        System.out.println("First request waiting: " + requestQueue.peek());
        System.out.println("Queue size after peek: " + requestQueue.size());

        // 2. Process and remove requests one by one until the queue is empty
        System.out.println("\n=== Processing Requests ===");
        String request;
        while ((request = requestQueue.poll()) != null) {
            System.out.println("Processing: " + request + " | Remaining: " + requestQueue.size());
        }

        // 3. Confirm the queue is empty
        System.out.println("\nQueue empty? " + requestQueue.isEmpty());
        System.out.println("poll() on empty queue: " + requestQueue.poll());
    }
}