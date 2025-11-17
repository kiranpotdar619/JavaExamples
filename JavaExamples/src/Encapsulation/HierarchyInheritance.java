package Encapsulation;

//Parent class
class Parent{
	int p;
	void display() {
		System.out.println("p : "+p);
	}
}

//1st child class
class child1 extends Parent{
	
	int a;
	void show() {
		System.out.println("a : "+a);
	}
}
//2nd child class
class child2 extends Parent{
	int b;
	void print() {
		System.out.println("b : "+b);
	}
}

public class HierarchyInheritance {
	public static void main(String args[])
	{
		//Parent P=new Parent();		//parent class object
		child1 aj=new child1();		//child class object
		child2 bj=new child2();
		
		
		
		Parent P ;
		P= new child2();
		
		P.p=300;
		P.display();
		bj.b=300;
		bj.p=200;
		aj.a=150;
		
		aj.show();
		bj.display();
		bj.print();
	}
}
