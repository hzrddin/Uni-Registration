package TASK2;

import java.util.concurrent.CopyOnWriteArraySet;

public class RegistrationSetTask implements Runnable {
    private final CopyOnWriteArraySet<String> courseSet;
    private final String[] courseCodes;

    public RegistrationSetTask(CopyOnWriteArraySet<String> courseSet, String[] courseCodes) {
        this.courseSet = courseSet;
        this.courseCodes = courseCodes;
    }

    @Override
    public void run() {
        for (String code : courseCodes) {
            // add() returns true if added, false if the code already exists
            boolean added = courseSet.add(code);
            System.out.println("[" + Thread.currentThread().getName() + "] add(" + code + ") = " + added
                    + (added ? "" : "  (duplicate rejected)"));
        }
    }
}