package TASK2;

import java.util.concurrent.CopyOnWriteArraySet;

public class RegistrationSetTask implements Runnable {
    private final CopyOnWriteArraySet<String> courseSet;
    private final String courseCode;

    public RegistrationSetTask(CopyOnWriteArraySet<String> courseSet, String courseCode) {
        this.courseSet = courseSet;
        this.courseCode = courseCode;
    }

    @Override
    public void run() {
        // Each thread adds one course code
        // add() returns true if added, false if the code already exists
        boolean added = courseSet.add(courseCode);
        System.out.println("[" + Thread.currentThread().getName() + "] add(" + courseCode + ") = " + added
                + (added ? "" : "  (duplicate rejected)"));
    }
}