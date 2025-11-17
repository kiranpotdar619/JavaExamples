package example2;

//nested-if else
public class Eligiblity {

	public static void main(String[] args) {
		
		int age = 20;
		char g = 'M';
		
		int c = g;
		
		String s= String.valueOf(age);
				//Integer.toString(age);
		
		if(age>=18) {
			if(g=='F')
			{
				System.out.println("Eligible for marriage.");
			}
			else if(age<21 && g=='M'){
				System.out.println("Not Eligible for marriage.");
			}
		}

		System.out.println("String : "+s+"\n"+g);
	}

}
