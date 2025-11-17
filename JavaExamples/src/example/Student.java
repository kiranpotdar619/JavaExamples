package example;

public class Student {
	
	//parameterized constructor
	public Student(int i, String name,double marks) {
		System.out.println("Id: "+i+"\nName: "+name+"\nMarks: "+marks);
	}
	
	public static void main(String[] args) {
		
		Student s = new Student(1,"Raj",85.9);//Object creation & constructor

	}

}
																																																																																																																																																																																																											