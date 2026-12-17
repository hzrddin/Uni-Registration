package TASK2;

import java.util.concurrent.CopyOnWriteArraySet;

public class SetMain {
    public static void main(String[] args) throws InterruptedException {
        CopyOnWriteArraySet<String> courseSet = new CopyOnWriteArraySet<>();

        // Thread 1: Adds initial course codes
        Thread t1 = new Thread(() -> {
            String[] courses = {"STIWK3014", "STIAK1113", "STIDK3014", "STIJK2024", "STINK2044"};
            for (String course : courses) {
                boolean added = courseSet.add(course);
                System.out.println("[" + Thread.currentThread().getName() + "] Add " + course + " -> " + added);
            }
        }, "SetThread-1");

        // Thread 2: Attempts to add duplicate course codes + 1 new course
        Thread t2 = new Thread(() -> {
            String[] duplicates = {"STIWK3014", "STIAK1113", "STIDK3014", "STIW3054"};
            for (String course : duplicates) {
                boolean added = courseSet.add(course);
                System.out.println("[" + Thread.currentThread().getName() + "] Add " + course + " -> " + added);
            }
        }, "SetThread-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        // 1. Display all unique course codes
        System.out.println("\n=== All Unique Course Codes ===");
        System.out.println(courseSet);
        System.out.println("Total unique courses: " + courseSet.size());

        // 2. Check whether a course code exists using contains()
        String checkCourse = "STIWK3014";
        System.out.println("Contains '" + checkCourse + "'? = " + courseSet.contains(checkCourse));

        // 3. Remove one course code using remove()
        String removeCourse = "STINK2044";
        courseSet.remove(removeCourse);
        System.out.println("\nAfter removing '" + removeCourse + "':");
        System.out.println(courseSet);
        System.out.println("Total unique courses: " + courseSet.size());
    }
}