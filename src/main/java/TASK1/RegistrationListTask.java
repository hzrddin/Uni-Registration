package TASK1;

import java.util.concurrent.CopyOnWriteArrayList;

public class RegistrationListTask implements Runnable {
    private final CopyOnWriteArrayList<String> registrationList;
    private final int startId;
    private final int endId;
    private static final String[] COURSES = {"STIWK3014", "STIAK1113", "STIDK3014", "STIJK2024", "STINK2044"};

    public RegistrationListTask(CopyOnWriteArrayList<String> registrationList, int startId, int endId) {
        this.registrationList = registrationList;
        this.startId = startId;
        this.endId = endId;
    }

    @Override
    public void run() {
        for (int i = startId; i <= endId; i++) {
            String record = "S" + i + " - " + COURSES[i % COURSES.length];
            registrationList.add(record);
            System.out.println("[" + Thread.currentThread().getName() + "] Added: " + record);
        }
    }
}