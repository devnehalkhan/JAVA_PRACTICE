package JAVA_DSA.HASHMAP;
 import java.util.*;
 
public class search {
     public static void main(String args[]){
        HashMap<String,Integer>map=new HashMap<>();
        
        map.put("India",140);
        map.put("China",165);
        map.put("US",30);
        if(map.containsKey("Indonesia")){
            System.out.println( "Key is present in the map");

        }
        else{
            System.out.println("Key is not present in the map");
        }
        


     }
    
}
