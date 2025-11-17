package AccessModifier;

public class TypeCasting1 {

	public static void main(String[] args) {
	
		char a = 'a';
		
		String s = String.valueOf(a);		//Widening type casting
		
		System.out.println(s);				//printing string
		
		float f = 23.45f;
		
		double d = f;			//float to double
		long l = (long)f;		//float to long
		
		System.out.println(d+"\n"+l);
		
		long l1=908723l;		
		float f1 = l1;			//long to float
		int i = (int)l1;		//long to int
		
		System.out.println(l1+"\n"+f1+"\n"+i);
		
	}

}
