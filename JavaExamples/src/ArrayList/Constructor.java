package ArrayList;

public class Constructor {

		Constructor(){
			System.out.println("Non-parameterized constructor");
		}
		
	 Constructor(int a,int b) {
			System.out.println(a+b);
		}
	 
	public static void main(String[] args) {

		Constructor c = new Constructor(4,6);
		Constructor c2 = new Constructor();
		
		Object[] arr = new Object[4];

	}

}
