package example2;

//switch case
public class Traffic {

	public static void main(String[] args) {
		
		String s="green";	//local string variable
		
		//switch condition
		switch(s) 
		{
		case "red":
					System.out.println("Stop");
					break;
		case "yellow":
					System.out.println("Slow down");
					break;
		case "green":
					System.out.println("Go");
					break;
		default :
					System.out.println("Invalid");		//default case
				
			
		}

	}

}
