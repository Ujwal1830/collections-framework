package map;

import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Ujwal");
        map.put(2, "Kiran");
        map.put(3, "Kartik");
        System.out.println(map);

        System.out.println(map.get(3));
        System.out.println(map.get(31));
        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue("Ujwal"));


    }
}
