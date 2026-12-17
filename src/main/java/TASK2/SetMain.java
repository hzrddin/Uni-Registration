package TASK2;

import java.util.concurrent.CopyOnWriteArraySet;

public class SetMain {
    public static void main(String[] args) throws InterruptedException {
        CopyOnWriteArraySet<String> courseSet = new CopyOnWriteArraySet<>();

        // 10 different course codes; 50 threads pick from them, so there will be many duplicates
        String[] courses = {"STIWK3014", "STIAK1113", "STIDK3014", "STIJK2024", "STINK2044",
                "STIWK2013", "STIAK2023", "STIDK2033", "STIJK3043", "STINK3053"};

        // Create and start 50 threads
        Thread[] threads = new Thread[50];
        for (int i = 0; i < 50; i++) {
            threads[i] = new Thread(new RegistrationSetTask(courseSet, courses[i % courses.length]));
            threads[i].start();
        }

        // Wait for all threads to finish
        for (Thread t : threads) {
            t.join();
        }

        // 1. Add a duplicate course code
        System.out.println("\nAdd duplicate 'STIWK3014': " + courseSet.add("STIWK3014"));

        // 2. Display all unique course codes
        System.out.println("\n=== Unique Course Codes ===");
        for (String code : courseSet) {
            System.out.println(code);
        }
        System.out.println("Total unique course codes: " + courseSet.size());

        // 3. Check whether a course code exists
        String searchCode = "STIDK3014";
        System.out.println("\nContains '" + searchCode + "'? " + courseSet.contains(searchCode));

        // 4. Remove one course code
        String removeCode = "STINK2044";
        System.out.println("\nRemove '" + removeCode + "': " + courseSet.remove(removeCode));
        System.out.println("Check '" + removeCode + "' after removal? " + courseSet.contains(removeCode));
        System.out.println("Total unique course codes after removal: " + courseSet.size());
    }
}