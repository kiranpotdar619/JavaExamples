package loops;

//Pattern loop
public class Pattern {

	public static void main(String[] args) {
		
		
		for(int i =1;i<=5;i++) 	//for loop for column
		{
			for(int j=1;j<=i;j++) {			//for loop for row
				System.out.print("* ");
			}
			System.out.println();
		}
	}

}
