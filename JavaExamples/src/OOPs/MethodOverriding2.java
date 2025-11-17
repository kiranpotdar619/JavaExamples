package OOPs;

//Parent class
class Sports{
	//creating a method 
	void play() {
		System.out.println("Playing game.");
	}
}

//Child class
class Football extends Sports{
	@Override			//creating a same method as in parent class
	void play() {
		System.out.println("Playing football.");
	}
}

//Main class
public class MethodOverriding2 {
	
	public static void main(String[] args) {
		Football f1 = new Football();			//creating child object
		f1.play();						//calling method

	}

}
