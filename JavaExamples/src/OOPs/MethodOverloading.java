package OOPs;

public class MethodOverloading {

	public int addition(int a, int b) {
		return a+b;
	}
	
	public double addition(double a, double b,double c) {			//Method addition Overloaded
		return a+b+c;
	}
	
	public int multiply(int a, int b) {
		return a*b;
	}
	
	public float multiply(float a, float b) {
		return a*b;
	}
	
	
	public static void main(String[] args) {
		
		MethodOverloading m = new MethodOverloading();
		
		System.out.println(m.addition(20,8));			//int addition called
		System.out.println(m.addition(4.5, 7.9, 6.5));		//double addition method called
		
		System.out.println(m.multiply(12, 7));
		System.out.println(m.multiply(3.3f, 7.0f));

	}

}
