package TASK3;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MapMain {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<String, String> registrationMap = new ConcurrentHashMap<>();

        // Two registration threads add 25 student-course records each (50 in total)
        Thread t1 = new Thread(new RegistrationMapTask(registrationMap, 1, 25), "RegThread-1");
        Thread t2 = new Thread(new RegistrationMapTask(registrationMap, 26, 50), "RegThread-2");

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("\nTotal registrations: " + registrationMap.size());

        // 1. Retrieve the course registered by a specific student
        System.out.println("\nCourse of S10: " + registrationMap.get("S10"));

        // 2. Update the course of a student
        String oldCourse = registrationMap.replace("S10", "STIWK2013");
        System.out.println("Updated S10: " + oldCourse + " -> " + registrationMap.get("S10"));
        System.out.println("Latest S10: "+ registrationMap.get("S10"));

        // 3. Check whether a student ID exists
        System.out.println("\nContains S25? " + registrationMap.containsKey("S25"));

        // 4. Remove a student registration
        System.out.println("\nRemove S25: " + registrationMap.remove("S25"));
        System.out.println("Contains S25 after removal? " + registrationMap.containsKey("S25"));
        System.out.println("Total registrations after removal: " + registrationMap.size());

        // 5. Display all registrations
        System.out.println("\n=== All Registrations ===");
        for (Map.Entry<String, String> entry : registrationMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}