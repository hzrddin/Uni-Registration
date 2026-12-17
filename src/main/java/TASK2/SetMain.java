package TASK2;

import java.util.concurrent.CopyOnWriteArraySet;


public class SetMain {
    public static void main(String[] args) {
        CopyOnWriteArraySet<String> courseCode = new CopyOnWriteArraySet<>();

        // Add course codes into the Set
        courseCode.add("STIWK3104");
        courseCode.add("STIAK1113");
        courseCode.add("STIDK2033");
        courseCode.add("STINK2044");
        courseCode.add("STIWK2013");

        // Attempt to add duplicate courses
        System.out.println("\n- Adding Duplicate Course Code -");
        boolean isAdded = courseCode.add("STIWK3104");
        System.out.println("Was duplicate STIWK3104 added?: " + isAdded);

        // Display all unique courses
        System.out.println("\n- Display All Unique Course Codes -");
        System.out.println(courseCode);
        System.out.println("Total unique courses: " + courseCode.size());

        // Check whether a course code exists
        System.out.println("\n- Check Whether Course Code Exists -");
        System.out.println("Does STIAK1113 exist?: " + courseCode.contains("STIAK1113"));

        // Remove one course code
        System.out.println("\n--- Remove STIAK1113 ---");
        System.out.println("Removing STIAK1113: " + courseCode.remove("STIAK1113"));
        System.out.println("All course codes after removal: " + courseCode);
        System.out.println("Total unique courses after removal: " + courseCode.size());
    }
}