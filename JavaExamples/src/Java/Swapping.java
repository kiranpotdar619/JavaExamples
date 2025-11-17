package Java;

//interview question
//swapping using 3rd variable
public class Swapping {

	public static void main(String[] args) {
		
		int a=4;
		int b=6;
		
		System.out.println("Before swap a= "+a+" b= "+b);
		
//		int temp=0;
//		temp=a;
//		a=b;
//		b=temp;
	
		a=a+b;  // 10
		b=a-b;	//4
		
		a=a-b;	// 10-4=6
		
		System.out.println("After swap a= "+a+" b= "+b);

	}

}
