package example3;

public class TwoDArray {

	public static void main(String[] args) {
		
		char c[][]= {{'a','e','i','o','u'},{'A','E','I','O','U'}};
		
		//outer for loop
		for(int i=0;i<2;i++) {
			//inner for loop
			for(int j=0;j<5;j++) {
				System.out.print(c[i][j]+" ");
			}		//end of inner loop
			System.out.println();		//prints next char on new line
		}	//end outer loop
		

	}

}