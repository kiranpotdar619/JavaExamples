package Encapsulation;

// Single Inheritance
//Parent class
class mywork{
	void data() {
		System.out.println("Welcome to 1st page.....");
	}
}

//child class
class mywork2 extends mywork{
	void data() {
		System.out.println("Welcome to 2nd page.....");
		
	}
}
public class Myapp {

	public static void main(String[] args) {
		mywork m1=new mywork();			//parent class obj
		mywork2 m2 = new mywork2();		//child class obj
		m1.data();
		m2.data();

	}

}
