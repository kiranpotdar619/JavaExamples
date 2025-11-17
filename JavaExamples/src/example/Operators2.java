package example;

public class Operators2 {

	public static void main(String[] args) {
		
		int a = 4;
		int b = 10;
		
		System.out.println(a++);//4,5
		System.out.println(--a);//5,4
		System.out.println(--b);//10,9
		System.out.println(b++ + b--);//9,10,10,9
	}

}
