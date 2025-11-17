package loops;

//fibonacci series
public class fibonacci {

	public static void main(String[] args) {		//main method
		int fibo=0;		//local int variable
		
		
		for(int i=0;i<=5;i++) {		//for loop from 0 to 5
			fibo = fibo + i;		//adding each value of i
		}
		System.out.println(fibo);
	}

}
