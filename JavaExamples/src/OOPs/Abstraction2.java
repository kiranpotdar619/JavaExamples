package OOPs;

//Abstract class
abstract class Company{
	abstract void details(int id,String name);
}

//Child class extending Abstract class 
class Employee extends Company{

	@Override
	void details(int id, String name) {
		System.out.println("Id : "+id+"\nName : "+name);
		
	}
	
}
public class Abstraction2 {

	public static void main(String[] args) {
		Employee emp = new Employee();		//creating child class object
		emp.details(130, "ABC");

	}

}
