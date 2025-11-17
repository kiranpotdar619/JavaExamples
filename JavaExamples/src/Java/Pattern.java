package Java;

//Pattern loop
public class Pattern {

	public static void main(String[] args) {
		
		String s="   Kiran   ";
		System.out.println(s + "\nValue: "+s.strip());
	
		
		for(int i =1;i<=5;i++) 	//for loop for column
		{
			
			for(int j=1;j<=5-i;j++) {			//for loop for row
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(" * ");
			}
			System.out.println();
		}
	}

}
