package OOPs;

//Abstract class
abstract class Games{
	abstract void play();			//abstract method
	void hockey(){
		System.out.println("Playing hockey.");
	}
}

//Child class extending Abstract class    
class Cricket extends Games{
	@Override
	void play() {				//defining method
	System.out.println("Playing cricket.");
	}
}

public class Abstraction1 {

	public static void main(String[] args) {
		Cricket c = new Cricket();			//child class object
		c.play();
		c.hockey();
	}

}
