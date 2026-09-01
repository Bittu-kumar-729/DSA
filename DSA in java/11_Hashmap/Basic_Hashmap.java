
import java.util.*;
public class Basic_Hashmap{
    public static void HashmapMethods(){
        // syntax
        HashMap<String, Integer> mp = new HashMap<>();

        // Addding element:
        // name -> key , age -> value 
        mp.put("Akash" , 34);
        mp.put("bittu" ,23);
        mp.put("Golu" ,20);
        mp.put("Aditya" ,18);
       
        System.out.println(mp+" ");
        //updating age
        mp.put("Aditya", 19);
        
        // System.out.println(mp +" ");
        
        // System.out.println(mp.remove("bittu"));
        // System.out.println(mp);
        // System.out.println(mp.containsKey("prince"));  // false bcz prince not exit:
        // System.out.println(mp.containsKey("Golu"));
        
        // if(mp.containsKey("adavik")){
        //     System.out.println("key is present in the map");
        // }else{
        //     System.out.println("key is not present in the map");
        // }
        // System.out.println(mp.get("Akash"));
        // System.out.println(mp.get("bittu"));


        // PRINTING using loop:
        // mp.entrySet()
        // mp is your HashMap.
        // The method entrySet() returns a set of all key–value pairs in the map.
        // Each pair is stored as an object of type Map.Entry<K, V>.
        for(Map.Entry<String, Integer> e : mp.entrySet()){   
            System.out.println(e.getKey() + " -> " + e.getValue());
    
        }
    }
        public static void main(String[] args) {
        HashmapMethods();
    }
}