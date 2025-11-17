package loops;

public class Swapping2 {

	public static void main(String[] args) {
		
		int a=6;
		int b=2;
		
		System.out.println("Before swap a= "+a+" b= "+b);
		
		a=a+b;	//8
		b=a-b;	//6
		a=a-b;	
		

		System.out.println("After swap a= "+a+" b= "+b);

	}

}
