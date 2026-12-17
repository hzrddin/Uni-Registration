package TASK1;

import java.util.concurrent.CopyOnWriteArrayList;

public class ListMain {
    public static void main(String[] args) throws InterruptedException {
        CopyOnWriteArrayList<String> registrationList = new CopyOnWriteArrayList<>();
        String[] courses = {"STIWK3014", "STIAK1113", "STIDK3014", "STIJK2024", "STINK2044"};

        // Thread 1: Adds students 1-25
        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 25; i++) {
                String record = String.format("S%04d - %s", i, courses[i % courses.length]);
                registrationList.add(record);
                System.out.println("[" + Thread.currentThread().getName() + "] Added: " + record);
            }
        }, "RegThread-1");

        // Thread 2: Adds students 26-50
        Thread t2 = new Thread(() -> {
            for (int i = 26; i <= 50; i++) {
                String record = String.format("S%04d - %s", i, courses[i % courses.length]);
                registrationList.add(record);
                System.out.println("[" + Thread.currentThread().getName() + "] Added: " + record);
            }
        }, "RegThread-2");

        // Start
        t1.start();
        t2.start();

        // Wait for all
        t1.join();
        t2.join();

        // 1. Display all registration records
        System.out.println("\n=== All Registration Records ===");
        for (String record : registrationList) {
            System.out.println(record);
        }

        // 2. Display total number of registration requests
        System.out.println("\nTotal Registration Requests: " + registrationList.size());

        // 3. Check whether a specific record exists
        String searchRecord = "S0010 - STIWK3014";
        System.out.println("Contains '" + searchRecord + "'? = " + registrationList.contains(searchRecord));

        // 4. Retrieve and display the record at index 10 using get()
        System.out.println("Record at index 10: " + registrationList.get(10));
    }
}