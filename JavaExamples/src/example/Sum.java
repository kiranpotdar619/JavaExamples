package example;

//Sum of digits
public class Sum {

	public static void main(String[] args) {
		int n = 3545255;
		int sum=0;
		
		while(n!=0) {
			int r=n%10;
			sum=sum+r;
			n/=10;
		}
		System.out.println(sum);
	}

}
