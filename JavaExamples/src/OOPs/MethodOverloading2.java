package OOPs;

public class MethodOverloading2 {
	//calculate area of square
	public double area(double a) {
		return a*a;
	}
	
	
	//calculate area of rectangle
	public int area(int l,int b) {
		return l*b;
	}
	
	public static void main(String[] args) {
		
		MethodOverloading2 m = new MethodOverloading2();			//creating object
		System.out.println("Area of square : "+m.area(5.5));			//calling and printing method 
		System.out.println("Area of rectangle : "+m.area(10, 8));
	}

}
