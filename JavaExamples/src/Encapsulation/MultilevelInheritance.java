package Encapsulation;

class India{
	India() {
		System.out.println("India is our country");
	}
}

class State extends India{
	State() {
		System.out.println("Maharastra is a state in India.");
	}
}

class City extends State{
	City() {
		System.out.println("Pune is a city in Maharashtra.");
	}
}
public class MultilevelInheritance {

	public static void main(String[] args) {
		
		City c = new City();
		//State s = new State();
		

	}

}
