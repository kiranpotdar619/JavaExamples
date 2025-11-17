package Java;

import java.util.Scanner;

public class Degree {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter degree fahrenheit");
		double a = sc.nextDouble();				// get input from user 
		
		double cel = ((a-32)*5)/9;			//convert farhenheit to degree celsius
		System.out.println(cel);	
		
	}

}
