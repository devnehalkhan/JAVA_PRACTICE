package JAVA_DSA.HASHMAP;

import java.util.*;

public class iteration {
    public static void main(String args[]){
        HashMap<String,Integer>map=new HashMap<>();
        
        map.put("India",140);
        map.put("China",165);
        map.put("US",30); 
        for(Map.Entry<String,Integer>e:map.entrySet()){
        System.out.println(e.getKey());
        System.out.println(e.getValue());
        }
        Set<String>keys=map.keySet();
        for(String key:keys){
            System.out.println(key+" "+map.get(key));


        }

    }
    
}
