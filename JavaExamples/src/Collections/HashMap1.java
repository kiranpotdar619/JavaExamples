package Collections;

import java.util.HashMap;

public class HashMap1 {

	 public static void main(String[] args) {

		    // Create a HashMap object called people
		    HashMap<String, Integer> map = new HashMap<String, Integer>();

		    // Adding keys and values (color, id)
		    map.put("Red", 101);
		    map.put("Blue", 103);
		    map.put("Yellow", 108);
		    map.put("Green", 102);
		   
		    System.out.println(map);
		   
		    for (String i : map.keySet()) {
		      System.out.println("key: " + i + ", value: " + map.get(i));
		    }
		  }
}