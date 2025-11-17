package example;

public class Variable1 {

	static int a = 4;  //static variable
	String s = "java";
	float b = 42.5f;
	
	public static void methodA() { //static method
	
		System.out.println("Static method block.");
	}
	
	public void method1() {
		int i = 4; //local variable
		String s2 = "ABCD";
		
		System.out.println("i: "+i+"\ns2: "+s2);
		
	}
	
	public static void main(String[] args) {
		
		Variable1 v1 = new Variable1();
		System.out.println(a);
		System.out.println(v1.s);
		System.out.println(v1.b);
		
		v1.method1();
		methodA();
		
	}

}
