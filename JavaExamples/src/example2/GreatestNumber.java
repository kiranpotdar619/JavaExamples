package example2;

//if-else
public class GreatestNumber {

	public void number(int a, int b) {		//non-static method
		if(a>b)
			System.out.println(a+ " is greater than "+b);
		else
			System.out.println(b+ " is greater than "+a);
	}
	
	public static void main(String[] args) {
	
		GreatestNumber num = new GreatestNumber();		// Object creation
		num.number(10, 20);	// method calling
		num.number(54, 30);
	}

}
