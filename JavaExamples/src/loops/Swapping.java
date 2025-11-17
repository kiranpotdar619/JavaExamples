package loops;

//interview question
//swapping using 3rd variable
public class Swapping {

	public static void main(String[] args) {
		
		int a=4;
		int b=6;
		
		System.out.println("Before swap a= "+a+" b= "+b);
		
		int temp=0;
		temp=a;
		a=b;
		b=temp;
		
		System.out.println("After swap a= "+a+" b= "+b);

	}

}
