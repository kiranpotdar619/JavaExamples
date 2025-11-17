package ArrayList;

import java.util.ArrayList;

public class ArrayList3 {

	public static void main(String[] args) {
		
		ArrayList<String> flowers = new ArrayList<>();		///Arraylist of String
		
		flowers.add("Rose");		//adding values into list
		flowers.add("Lilly");
		flowers.add("Sunflower");
		flowers.add("Lotus");
		
		System.out.println(flowers);
		System.out.println(flowers.get(3));
		System.out.println(flowers.indexOf("Lotus"));
		
		
	}

}
