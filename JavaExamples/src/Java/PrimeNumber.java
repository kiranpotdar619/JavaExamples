package Java;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		
		//for loop from 1 to n 
		for(int i=1;i<=n;i++) 
		{
			if(n%i==0)		//check if n is divisible by i
				count++;
		}
		if(count==2)		//prime num is only divisible twice
			System.out.println(n+" is prime number.");
		else 
			System.out.println(n+" is not prime number.");

	}
}
