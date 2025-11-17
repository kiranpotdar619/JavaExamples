package Collections;

import java.util.Hashtable;

public class HashTable1 
{
    public static void main(String args[]) 
    {
        

        Hashtable<String, Integer> ht = new Hashtable<>();

        // Adding elements to the Hashtable
        ht.put("North ", 1);
        ht.put("East ", 2);
        ht.put("West ", 3);
        ht.put("South ", 4);
        
        // printing the Hashtable elements
        System.out.println("Hashtable Elements: " + ht);
        
        for(String i :ht.keySet()) {
        	System.out.println("key: " + i + ", value: " + ht.get(i));
        }
    }
}