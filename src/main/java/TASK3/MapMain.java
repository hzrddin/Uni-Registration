package TASK3;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MapMain {
    public static void main(String[] args) {
        ConcurrentHashMap<String, String> courseRecords = new ConcurrentHashMap<>();

        // Add 50 student-course records
        courseRecords.put("S001", "STIWK3104");
        courseRecords.put("S002", "STIAK1113");
        courseRecords.put("S003", "STIDK2033");
        courseRecords.put("S004", "STINK2044");
        courseRecords.put("S005", "STIWK2013");
        courseRecords.put("S006", "STIWK3104");
        courseRecords.put("S007", "STIAK1113");
        courseRecords.put("S008", "STIDK2033");
        courseRecords.put("S009", "STINK2044");
        courseRecords.put("S010", "STIWK2013");
        courseRecords.put("S011", "STIWK3104");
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

        // Retrieve the course registered by a specific student
        System.out.println("\n- Retrieve S044 -");
        System.out.println("S044 is registered for: " + courseRecords.get("S044"));

        // Update the course of a student
        System.out.println("\n- Updating S037 (STIAK1113 to STIDK2033) -");
        System.out.println("Previous course for S037: " + courseRecords.replace("S037", "STIDK2033"));
        System.out.println("Updated course for S037: " + courseRecords.get("S037"));

        // Check whether a student ID exists
        System.out.println("\n- Check Whether S050 Exists -");
        System.out.println("Does S050 exist?: " + courseRecords.containsKey("S050"));

        // Remove a student registration
        System.out.println("\n- Remove S050 (STIWK2013) -");
        System.out.println("Removed course for S050: " + courseRecords.remove("S050"));
        System.out.println("Check S050 after removal: " + courseRecords.get("S050"));

        // Display all registrations
        System.out.println("\n- Display All Records (" + courseRecords.size() + " total) -");
        for (Map.Entry<String, String> entry : courseRecords.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}