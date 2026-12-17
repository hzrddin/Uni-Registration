package TASK4;

import java.util.concurrent.ConcurrentLinkedQueue;

public class QueueMain {
    public static void main(String[] args) {
        ConcurrentLinkedQueue<String> courseRecords = new ConcurrentLinkedQueue<>();

        // Add registration requests into the queue
        courseRecords.offer("S001 - STIWK3104");
        courseRecords.offer("S002 - STIAK1113");
        courseRecords.offer("S003 - STIDK2033");
        courseRecords.offer("S004 - STINK2044");
        courseRecords.offer("S005 - STIWK2013");
        courseRecords.offer("S006 - STIWK3104");
        courseRecords.offer("S007 - STIAK1113");
        courseRecords.offer("S008 - STIDK2033");
        courseRecords.offer("S009 - STINK2044");
        courseRecords.offer("S010 - STIAK1113");

        // Display the first request waiting to be processed
        System.out.println("\n- Display First Request -");
        System.out.println("First request: " + courseRecords.peek());

        // Process and remove requests one by one
        System.out.println("\n- Process All Requests -");
        while (!courseRecords.isEmpty()) {
            System.out.println("Processing: " + courseRecords.poll());
        }

        // Confirm the queue is empty
        System.out.println("\n- Check if Queue Empty -");
        System.out.println("Is queue empty?: " + courseRecords.isEmpty());
    }
}