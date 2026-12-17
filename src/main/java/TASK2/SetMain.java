package TASK2;

import java.util.concurrent.CopyOnWriteArraySet;

public class SetMain {
    public static void main(String[] args) throws InterruptedException {
        CopyOnWriteArraySet<String> courseSet = new CopyOnWriteArraySet<>();

        // T1 adds 6 codes; T2 adds 7 codes; 3 duplicates
        String[] codes1 = {"STIWK3014", "STIAK1113", "STIDK3014", "STIJK2024", "STINK2044", "STIWK2013"};
        String[] codes2 = {"STIAK2023", "STIWK3014", "STIDK2033", "STIJK2024", "STIJK3043", "STINK3053", "STIAK1113"};

        Thread t1 = new Thread(new RegistrationSetTask(courseSet, codes1), "CourseThread-1");
        Thread t2 = new Thread(new RegistrationSetTask(courseSet, codes2), "CourseThread-2");

        t1.start();
        t2.start();
        t1.join();
        t2.join();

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