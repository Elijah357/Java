package ds;

import java.util.*;

public class Ds {
    static void list(){
        List<String> names = new ArrayList<>();
        names.add("Elijah");
        names.add("Tolulope");
        names.add("Prosper");
        names.add("Micheal");
        names.add("Dare");

        for (String name : names) {
            System.out.println(name);
        }
    }
    static void set(){
        Set<String> names = new HashSet<>();
        names.add("Elijah");
        names.add("Elijah");
        names.add("Prosper");
        names.add("Micheal");
        names.add("Dare");

        for (String name : names) {
            System.out.println(name);
        }
    }
    static void map() {
        Map<String, Long> contact = new HashMap();
        contact.put("Francis_java", 80822847464L);
        contact.put("Zamani_java", 80822858464L);
        contact.put("Pizu_java", 80822832464L);
        System.out.println(contact.get("Francis_java"));


    }



    public static void main(String[] args) {
        //list();
        //set();
        //map();

    }
}
