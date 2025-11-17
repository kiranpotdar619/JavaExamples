package loops;

public class WhileLoop {

	public static void main(String[] args) {		//main method
		int n = 12356;		//local input variable
		
		while(n!=0) {		
			//while loop
			if(n==123) {
				n=n/10;
				continue;
			}
			System.out.println(n%10);			//modulus operation
			
			n=n/10;								//dividing n 
			
			
			
		}

	}

}
