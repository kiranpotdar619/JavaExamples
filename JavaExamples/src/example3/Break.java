package example3;

public class Break {

	public static void main(String[] args) {
		
		String str[] = {"Pune","Mumbai","Delhi","Chennai"};
		
		//for-each loop
		for(String s:str) {			
			if(s.equals("Delhi")) {			
				System.out.println("Found city : "+s);		//print found city name
				break;
			}
			System.out.println(s);		//print other city name
		}

	}

}
