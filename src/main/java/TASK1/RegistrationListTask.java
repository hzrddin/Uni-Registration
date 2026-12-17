package TASK1;

import java.util.concurrent.CopyOnWriteArrayList;

public class RegistrationListTask implements Runnable {
    private final CopyOnWriteArrayList<String> registrationList;
    private final int studentId;
    private static final String[] COURSES = {"STIWK3014", "STIAK1113", "STIDK3014", "STIJK2024", "STINK2044"};

    public RegistrationListTask(CopyOnWriteArrayList<String> registrationList, int studentId) {
        this.registrationList = registrationList;
        this.studentId = studentId;
    }

    @Override
    public void run() {
        // Each thread adds one registration record
        String record = "S" + studentId + " - " + COURSES[studentId % COURSES.length];
        registrationList.add(record);
        System.out.println("[" + Thread.currentThread().getName() + "] Added: " + record);
    }
}