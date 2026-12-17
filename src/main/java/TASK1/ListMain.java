package TASK1;

import java.util.concurrent.CopyOnWriteArrayList;

public class ListMain {
    public static void main(String[] args) throws InterruptedException {
        CopyOnWriteArrayList<String> registrationList = new CopyOnWriteArrayList<>();

        // Create 50 threads
        Thread[] threads = new Thread[50];
        for (int i = 1; i <= 50; i++) {
            threads[i - 1] = new Thread(new RegistrationListTask(registrationList, i, i), "RegThread-" + i);
        }

        // Start
        for (Thread t : threads) {
            t.start();
        }

        // Wait
        for (Thread t : threads) {
            t.join();
        }

        // 1. Display all registration records
        System.out.println("\n=== All Registration Records ===");
        for (String record : registrationList) {
            System.out.println(record);
        }

        // 2. Display total number of registration requests
        System.out.println("\nTotal Registration Requests: " + registrationList.size());

        // 3. Check specific record
        String search = "S10 - STIWK3014";
        System.out.println("Contains '" + search + "'? " + registrationList.contains(search));

        // 4. Retrieve the record at index 10
        System.out.println("Record at index 10: " + registrationList.get(10));
    }
}