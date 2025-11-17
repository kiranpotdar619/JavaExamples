package Encapsulation;

public class Student {

	private int rollno;
	private String name;
	private double marks;
	
	
	//constructor
	public Student(int rollno, String name, double marks) {
	
		this.rollno = rollno;
		this.name = name;
		this.marks = marks;
	}

	public void display() {			//method to display details
			System.out.println(rollno+" "+name+" "+marks);	
	}

	public static void main(String[] args) {
	
		Student s = new Student(1,"A",53.14);
		s.display();
	}

}
