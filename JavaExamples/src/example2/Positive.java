package example2;

//if condition
public class Positive{

		public static void number(int a) {	//static method
			if(a>0)
			{
				System.out.println(a +" is positive number");
			}
			
			else if(a<0)
			{
				System.out.println(a+" is negative number");
			}
			else
				System.out.println(a+" is zero");
			
		}

		public static void main(String[] args) {
			
			Positive.number(45);  // method calling
			Positive.number(-58);
			Positive.number(0);
			
		}
	

}
