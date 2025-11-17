package example;

import java.lang.reflect.Array;

public class Array1 {
	
	public static void main(String[] args) {
		int a[] = {1,2,5,8,6,3};
		
		
		String s[] =  {"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"};

		System.out.println(a[5]);//3
		System.out.println(a[2]);//5
		
		System.out.println(s[6]);//Sunday
		System.out.println(s[2]);//Wednesday
		
		int even[]=new int[6];
		int odd[] = new int[6];
		
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				even[i]=a[i];
				System.out.println("Even : "+even[i]);
			}
			else {
				odd[i]=a[i];
				System.out.println("Odd : "+odd[i]);
			}
		}
		
		
		}

}
