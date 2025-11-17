package ArrayList;

import java.util.ArrayList;

public class ArrayList1 {

	public static void main(String[] args) {
		
		ArrayList<Integer> num = new ArrayList<Integer>();
		
		num.add(1);
		num.add(4);
		num.add(6);
		num.add(9);
		
		for(int n: num) {
			System.out.println(n);
		}
		
	}

}
