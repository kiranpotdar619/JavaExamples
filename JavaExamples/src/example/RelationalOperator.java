package example;

public class RelationalOperator {

	public static void main(String[] args) {
	
		int a = 300;
		int b = 300;
		
		if(a!=b) {
			System.out.println("a is not equal to b");
		}
		else
		{
			System.out.println("a is equal to b");
		}
		
		String c = "HELLO";
		String d = "hello";
		
		//Both are different entity
		//String comparison 1 - it is a case sensitive
		
		if(c==d) {
			System.out.println("c and d are equal for the 1st way");
		}
		else {
			System.out.println("c and d are not equal for the 1st way");
		}
		
		//String comparison 2 -it is case sensitive 
		if(c.equals(d)) {
			System.out.println("c and d are equal for the 2nd way.");
		}
		else {
			System.out.println("c and d are not equal for the 2nd way.");
		}
		
		//String comparison 3 - it is not case sensitive
		
		if(c.equalsIgnoreCase(d)){
			System.out.println("c and d are equal for 3rd way");
		}
		else {
			System.out.println("c and d are not equal for 3rd way");
		}
	}

}
