package example3;

public class Break2 {

	public static void main(String[] args) {
		
		int a[]= {1,2,3,4,5,6};		//int array
		
		//for each loop
		for(int i:a) {
			//while loop 
			while(i<=4) {
				System.out.println(i);
				break;
			}
		}

	}

}
