package TASK3;

import java.util.concurrent.ConcurrentHashMap;

public class RegistrationMapTask implements Runnable {
    private final ConcurrentHashMap<String, String> registrationMap;
    private final int startId;
    private final int endId;
    private static final String[] COURSES = {"STIWK3014", "STIAK1113", "STIDK3014", "STIJK2024", "STINK2044"};

    public RegistrationMapTask(ConcurrentHashMap<String, String> registrationMap, int startId, int endId) {
        this.registrationMap = registrationMap;
        this.startId = startId;
        this.endId = endId;
    }

    @Override
    public void run() {
        for (int i = startId; i <= endId; i++) {
            String studentId = "S" + i;
            String course = COURSES[i % COURSES.length];
            registrationMap.put(studentId, course);
            System.out.println("[" + Thread.currentThread().getName() + "] Registered: " + studentId + " -> " + course);
        }
    }
}