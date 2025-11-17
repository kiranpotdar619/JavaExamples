package loops;

import java.util.Scanner;

public class FizzBuzz {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);			//Scanner class
		System.out.println("Enter n : ");				//input from user
		int n = sc.nextInt();

		//for loop from 1 to n
		for(int i=1;i<=n;i++) {
			if(i%3==0 && i%5==0)		//check if i is multiple of both 3 and 5
			{
				System.out.println("FizzBuzz");
			}
			else if(i%3==0)				//check if i is multiple of 3 
				System.out.println("Fizz");
			else if(i%5==0)				//check if i is multiple of 5
				System.out.println("Buzz");
			else
				System.out.println(i);
		}
		
	}

}
