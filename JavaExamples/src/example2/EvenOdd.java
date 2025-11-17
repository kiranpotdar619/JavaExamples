package example2;

//if-else
public class EvenOdd {

	public EvenOdd(int n) {		//parameterized constructor
		if(n%2==0)
		{
			System.out.println(n+" is even number.");
		}
		else
			System.out.println(n+" is odd number.");
	}
	
	public static void main(String[] args) {	//main method
		EvenOdd o = new EvenOdd(5);			//object creation
		EvenOdd e = new EvenOdd(34);
	}
}
