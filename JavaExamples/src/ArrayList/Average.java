package ArrayList;

import java.util.ArrayList;

public class Average {

	public static void main(String[] args) {
		
		double avg=0;
		
		ArrayList<Double> arr= new ArrayList<>();
		
		arr.add(2.3);
		arr.add(8.3);
		arr.add(5.0);
		arr.add(9.5);
		
		//for each loop
		for(double d : arr) {
			avg=avg+d;		//adding values from array
		}
		avg=avg/arr.size();			//dividing by arraylist size
		System.out.println("Average :"+avg);
	}

}
