package example3;

public class TwoDArray2 {

	public static void main(String[] args) {
		
		int a[][]= {{11,22,33,44,55},{66,77,88,99,100}};		//multidimensional array
		
		//outer for loop  
		for(int i=0;i<2;i++) {
			//inner for loop
			for(int j=0;j<5;j++) {
				System.out.println(a[i][j]);
			}//end of inner loop
		}//end of outer loop
	}

}
