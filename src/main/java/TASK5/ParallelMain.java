package TASK5;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ParallelMain {
    public static void main(String[] args) {
        ConcurrentHashMap<String, String> courseRecords = new ConcurrentHashMap<>();

        // 50 Registration data
        courseRecords.put("S001", "STIWK3104");
        courseRecords.put("S002", "STIAK1113");
        courseRecords.put("S003", "STIDK2033");
        courseRecords.put("S004", "STINK2044");
        courseRecords.put("S005", "STIWK2013");
        courseRecords.put("S006", "STIDK2033");
        courseRecords.put("S007", "STIAK1113");
        courseRecords.put("S008", "STIDK2033");
        courseRecords.put("S009", "STINK2044");
        courseRecords.put("S010", "STIWK2013");
        courseRecords.put("S011", "STIDK2033");
        courseRecords.put("S012", "STIAK1113");
        courseRecords.put("S013", "STIDK2033");
        courseRecords.put("S014", "STINK2044");
        courseRecords.put("S015", "STIWK2013");
        courseRecords.put("S016", "STIWK3104");
        courseRecords.put("S017", "STIAK1113");
        courseRecords.put("S018", "STIDK2033");
        courseRecords.put("S019", "STINK2044");
        courseRecords.put("S020", "STIWK2013");
        courseRecords.put("S021", "STIWK3104");
        courseRecords.put("S022", "STIAK1113");
        courseRecords.put("S023", "STIDK2033");
        courseRecords.put("S024", "STINK2044");
        courseRecords.put("S025", "STIWK2013");
        courseRecords.put("S026", "STIWK3104");
        courseRecords.put("S027", "STIAK1113");
        courseRecords.put("S028", "STIDK2033");
        courseRecords.put("S029", "STINK2044");
        courseRecords.put("S030", "STIWK2013");
        courseRecords.put("S031", "STIWK3104");
        courseRecords.put("S032", "STIAK1113");
        courseRecords.put("S033", "STIDK2033");
        courseRecords.put("S034", "STINK2044");
        courseRecords.put("S035", "STIWK2013");
        courseRecords.put("S036", "STIWK3104");
        courseRecords.put("S037", "STIAK1113");
        courseRecords.put("S038", "STIDK2033");
        courseRecords.put("S039", "STINK2044");
        courseRecords.put("S040", "STIWK2013");
        courseRecords.put("S041", "STIWK3104");
        courseRecords.put("S042", "STIAK1113");
        courseRecords.put("S043", "STIDK2033");
        courseRecords.put("S044", "STINK2044");
        courseRecords.put("S045", "STIWK2013");
        courseRecords.put("S046", "STIWK3104");
        courseRecords.put("S047", "STIAK1113");
        courseRecords.put("S048", "STIDK2033");
        courseRecords.put("S049", "STINK2044");
        courseRecords.put("S050", "STIWK2013");

        // Student count for each course (derived automatically)
        ConcurrentHashMap<String, Long> totals = new ConcurrentHashMap<>();

        System.out.println("\n- Student Count Per Course -");
        courseRecords.values()
                .parallelStream()
                .distinct()
                .forEach(course -> {
                    long total = courseRecords.values()
                            .parallelStream()
                            .filter(c -> c.equals(course))
                            .count();
                    totals.put(course, total);
                    System.out.println(course + " : " + total);
                });

        // Identify the most popular course
        System.out.println("\n- Most Popular Course -");
        totals.entrySet()
                .parallelStream()
                .max(Map.Entry.<String, Long>comparingByValue().thenComparing(Map.Entry.comparingByKey()))
                .ifPresent(e -> System.out.println(e.getKey() + " : " + e.getValue() + " students"));

        // Display thread names used during processing using forEach()
        System.out.println("\n- Thread Names Used During Parallel Processing -");
        courseRecords.values()
                .parallelStream()
                .forEach(course -> System.out.println(Thread.currentThread().getName() + " processing " + course));
    }
}