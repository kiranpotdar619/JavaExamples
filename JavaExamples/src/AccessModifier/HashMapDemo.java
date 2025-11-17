package AccessModifier;

import java.util.HashMap;
import java.util.Hashtable;

public class HashMapDemo {

	public static void main(String[] args) {
	
		Hashtable<String, Integer>  hm= new Hashtable<String, Integer>();
		hm.put("Jan", 1);
		hm.put("Feb", 2);
		hm.put("Mar", 3);
		hm.put("Apr", 4);
		
		System.out.println(hm);
		
	}

}
