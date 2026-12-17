package TASK4;

import java.util.concurrent.ConcurrentLinkedQueue;

public class RegistrationQueueTask implements Runnable {
    private final ConcurrentLinkedQueue<String> requestQueue;
    private final int startId;
    private final int endId;
    private static final String[] COURSES = {"STIWK3014", "STIAK1113", "STIDK3014", "STIJK2024", "STINK2044"};

    public RegistrationQueueTask(ConcurrentLinkedQueue<String> requestQueue, int startId, int endId) {
        this.requestQueue = requestQueue;
        this.startId = startId;
        this.endId = endId;
    }

    @Override
    public void run() {
        for (int i = startId; i <= endId; i++) {
            String request = "S" + i + " - " + COURSES[i % COURSES.length];
            requestQueue.offer(request);
            System.out.println("[" + Thread.currentThread().getName() + "] Queued: " + request);
        }
    }
}