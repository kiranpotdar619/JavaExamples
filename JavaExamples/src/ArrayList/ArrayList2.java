package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayList2 {

	public static void main(String[] args) {
		ArrayList list = new ArrayList();			//Arraylist with mix data type
		ArrayList<Integer> arr = new ArrayList<Integer>();			//Arraylist of Integer
		
		arr.add(1);				//Adding values into integer arraylist
		arr.add(4);
		arr.add(7);
		
		list.add("Hii");		////Adding values into mixed type arraylist
		list.add(39);
		list.add('s');
		
		System.out.println(list.size()); //size of Arraylist
		System.out.println(list);		//print list
		list.add(78.97);
		//list.remove(1);
		//list.clear();
		System.out.println(list.get(3));  
		
		System.out.println(arr);
	

	}

}
