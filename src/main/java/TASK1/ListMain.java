package TASK1;

import java.util.concurrent.CopyOnWriteArrayList;

public class ListMain {
    public static void main(String[] args) {

        //50 Registration
        CopyOnWriteArrayList<String> registrations = new CopyOnWriteArrayList<>();
        registrations.add("S001");
        registrations.add("S002");
        registrations.add("S003");
        registrations.add("S004");
        registrations.add("S005");
        registrations.add("S006");
        registrations.add("S007");
        registrations.add("S008");
        registrations.add("S009");
        registrations.add("S010");
        registrations.add("S011");
        registrations.add("S012");
        registrations.add("S013");
        registrations.add("S014");
        registrations.add("S015");
        registrations.add("S016");
        registrations.add("S017");
        registrations.add("S018");
        registrations.add("S019");
        registrations.add("S020");
        registrations.add("S021");
        registrations.add("S022");
        registrations.add("S023");
        registrations.add("S024");
        registrations.add("S025");
        registrations.add("S026");
        registrations.add("S027");
        registrations.add("S028");
        registrations.add("S029");
        registrations.add("S030");
        registrations.add("S031");
        registrations.add("S032");
        registrations.add("S033");
        registrations.add("S034");
        registrations.add("S035");
        registrations.add("S036");
        registrations.add("S037");
        registrations.add("S038");
        registrations.add("S039");
        registrations.add("S040");
        registrations.add("S041");
        registrations.add("S042");
        registrations.add("S043");
        registrations.add("S044");
        registrations.add("S045");
        registrations.add("S046");
        registrations.add("S047");
        registrations.add("S048");
        registrations.add("S049");
        registrations.add("S050");

        //Print All Record
        System.out.println("\n- Registration Records -");
        for (String record : registrations) {
            System.out.println(record);
        }

        //Total
        System.out.println("\n- Total Registrations -");
        System.out.println("Total registrations: " + registrations.size());

        //Specific Registration
        System.out.println("\n- Contains Registrations -");
        System.out.println("Does registrations contain S050?: " + registrations.contains("S050"));

        //Index 10
        System.out.println("\n- Registrations at Index Position 10 -");
        System.out.println("Registration Record at Index 10: " + registrations.get(10));
    }
}