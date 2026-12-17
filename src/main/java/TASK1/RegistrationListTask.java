package TASK1;

import java.util.concurrent.CopyOnWriteArrayList;

public class RegistrationListTask implements Runnable {
    private final CopyOnWriteArrayList<String> registrationList;
    private final int startId;
    private final int endId;
    private final String[] courses = {"STIW3014", "STIA1113", "STID3014", "STIJ2024", "STIN2044"};

    public RegistrationListTask(CopyOnWriteArrayList<String> registrationList, int startId, int endId) {
        this.registrationList = registrationList;
        this.startId = startId;
        this.endId = endId;
    }

    @Override
    public void run() {
        for (int i = startId; i <= endId; i++) {
            String record = String.format("S%04d - %s", i, courses[i % courses.length]);
            registrationList.add(record);
            System.out.println("[" + Thread.currentThread().getName() + "] Added: " + record);
        }
    }
}