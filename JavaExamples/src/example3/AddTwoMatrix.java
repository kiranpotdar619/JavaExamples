package example3;

public class AddTwoMatrix {

	public static void main(String[] args) {
		
		int a1[][] = {{1,2},{2,3},{4,7}};
		int a2[][] = {{3,7},{7,4},{5,5}};
		
		int len1 = a1.length;
		int len2 = a1[0].length;
		
		int sum[][] = new int[len1][len2];
		
		for(int i=0;i<len1;i++) {
			for(int j=0;j<len2;j++) {
				sum[i][j] = a1[i][j] + a2[i][j] ;
				//sum[0][0] = 1+3 = 4
				//sum[0][1] = 
				System.out.print(sum[i][j]+" ");
			}
			//System.out.println(",");
		}
		
	}

}
