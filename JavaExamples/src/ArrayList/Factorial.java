package ArrayList;

import java.util.ArrayList;

public class Factorial {

	public static void main(String[] args) {
		
		int fact=1;
		
		ArrayList<Integer> arr = new ArrayList<Integer>();
		
		arr.add(3);
		arr.add(4);
		arr.add(7);
		arr.add(6);
		
		System.out.println(arr);
		
		//outer loop
		for(int i:arr) {
			//inner loop
			for(int j=1;j<=i;j++) {
				fact=fact*j;	// factorial of num
			}	
			System.out.println("Factorial of: "+i+" is "+fact);
			fact=1;		//initializing fact to 1
		}
	}

}
