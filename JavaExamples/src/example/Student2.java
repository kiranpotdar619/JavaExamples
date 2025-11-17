package example;

public class Student2 {

	int id;
	String name;
	double marks1, marks2, marks3;
	
	
	public double result(double marks1,double marks2,double marks3) {
		double sum = marks1+ marks2+marks3;
		return sum;
	}
	
	
	public static void main(String[] args) {
		
		Student2 s2 = new Student2();
		System.out.println(s2.result(59.8, 70, 99.20));

	}

}
