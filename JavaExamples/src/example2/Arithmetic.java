package example2;

//switch case
public class Arithmetic {

	public static void main(String[] args) {
	
		int i=3;		//local variables
		int a=21;
		int b=12;
		
		switch(i) {			//switch case
		case 1 : System.out.println(a+" + "+b+" = "+(a+b));
					break;
		case 2 : System.out.println(a+" - "+b+" = "+(a-b));
					break;
		case 3 : System.out.println(a+" * "+b+" = "+(a*b));
					break;
		case 4 : System.out.println(a+" / "+b+" = "+(a/b));
					break;
		case 5 : System.out.println(a+" % "+b+" = "+(a%b));
					break;
		default : System.out.println("Invalid Operation");
		
		}
		
	}

}
