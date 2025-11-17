package Encapsulation;


class Employee {
	    void salary() {
	        System.out.println("Salary= 200000");
	    }
	}

class Tester extends Employee { 
	// Tester class inherits from Employee class
	    void bonus() {
	        System.out.println("Bonus=50000");
	    }
	}

public class SingleInheritance {
	    public static void main(String args[]) {
	        Tester t = new Tester();
	        t.salary(); // calls method of Employee class
	        t.bonus(); // calls method of Tester class
	    }

}
