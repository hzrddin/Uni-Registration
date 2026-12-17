//package TASK5;
//
//import java.util.List;
//import java.util.Map;
//import java.util.Set;
//import java.util.concurrent.ConcurrentHashMap;
//import java.util.concurrent.CopyOnWriteArraySet;
//import java.util.stream.Collectors;
//
//public class ParallelMain {
//    public static void main(String[] args) throws InterruptedException {
//        // Registration data from Task 3 (student ID -> course)
//        ConcurrentHashMap<String, String> registrationMap = new ConcurrentHashMap<>();
//
//        Thread t1 = new Thread(new RegistrationMapTask(registrationMap, 1, 25), "RegThread-1");
//        Thread t2 = new Thread(new RegistrationMapTask(registrationMap, 26, 50), "RegThread-2");
//        t1.start();
//        t2.start();
//        t1.join();
//        t2.join();
//
//        // Late registrations during add/drop (S51-S58 join STIWK3014), so one course clearly leads
//        for (int i = 51; i <= 58; i++) {
//            registrationMap.put("S" + i, "STIWK3014");
//        }
//
//        System.out.println("\nTotal registrations: " + registrationMap.size());
//
//        // 1. Count the number of students registered for each course (parallelStream + filter + count)
//        List<String> courses = registrationMap.values().stream()
//                .distinct()
//                .sorted()
//                .collect(Collectors.toList());
//
//        ConcurrentHashMap<String, Long> courseCounts = new ConcurrentHashMap<>();
//        System.out.println("\n=== Students per Course ===");
//        for (String course : courses) {
//            long count = registrationMap.values().parallelStream()
//                    .filter(c -> c.equals(course))
//                    .count();
//            courseCounts.put(course, count);
//            System.out.println(course + " : " + count);
//        }
//
//        // 2. Identify the most popular course (all courses that share the highest count)
//        long maxCount = courseCounts.values().stream().max(Long::compare).get();
//        System.out.println("\n=== Most Popular Course ===");
//        courseCounts.entrySet().stream()
//                .filter(e -> e.getValue() == maxCount)
//                .forEach(e -> System.out.println(e.getKey() + " with " + e.getValue() + " students"));
//
//        // 3. Display thread names used during parallel processing (parallelStream + forEach)
//        Set<String> threadNames = new CopyOnWriteArraySet<>();
//        registrationMap.entrySet().parallelStream().forEach(entry -> {
//            threadNames.add(Thread.currentThread().getName());
//            try {
//                Thread.sleep(5); // simulate processing time for each registration
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//            }
//        });
//
//        System.out.println("\n=== Threads Used in Parallel Processing ===");
//        for (String name : threadNames) {
//            System.out.println(name);
//        }
//        System.out.println("Total threads used: " + threadNames.size());
//    }
//}