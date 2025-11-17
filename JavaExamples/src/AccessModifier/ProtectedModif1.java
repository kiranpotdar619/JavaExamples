package AccessModifier;


//child class extends parent class from same package
public class ProtectedModif1 extends ProtectedModif{

	public static void main(String[] args) {
		
	ProtectedModif1 p = new ProtectedModif1();
	System.out.println(p.a);		//parent class variables
	System.out.println(p.b);

	p.showData();				//parent class methods
	
	
	}

}
