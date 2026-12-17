package TASK1;

import java.util.concurrent.CopyOnWriteArrayList;

public class ListMain {
    public static void main(String[] args) throws InterruptedException {
        CopyOnWriteArrayList<String> registrationList = new CopyOnWriteArrayList<>();

        // Two registration threads add 25 records each (50 in total)
        Thread t1 = new Thread(new RegistrationListTask(registrationList, 1, 25), "RegThread-1");
        Thread t2 = new Thread(new RegistrationListTask(registrationList, 26, 50), "RegThread-2");

        t1.start();
        t2.start();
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
        String search = "S0010 - STIWK3014";
        System.out.println("Contains '" + search + "'? " + registrationList.contains(search));

        // 4. Retrieve the record at index 10
        System.out.println("Record at index 10: " + registrationList.get(10));
    }
}