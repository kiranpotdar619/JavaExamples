package example2;

//for loop
public class Factorial {

	public int Fact(int n) {		//non static method
		int fact = 1;
		for(int i=1;i<=n;i++) {		//for loop
			 fact = fact * i;
		}
		return fact;				//return result
	}
	
	
	public static void main(String[] args) {
		
		Factorial f = new Factorial();
		System.out.println("Factorial : "+f.Fact(5));		//print factorial of num

	}

}
