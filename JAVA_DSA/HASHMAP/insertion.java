package JAVA_DSA.HASHMAP;
import java.util.*;
public class insertion {
    public static void main(String args[]){
        HashMap<String,Integer>map=new HashMap<>();
        map.put("India",150);
        map.put("China",120);
        map.put("US",30);
        System.out.println(map);
        map.put("China",145);
        System.out.println(map);
    

    }
    
}
