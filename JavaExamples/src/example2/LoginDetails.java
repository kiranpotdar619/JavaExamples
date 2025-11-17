package example2;

//Nested if-else
public class LoginDetails {

	public void checkLogin(String username, String password) {		// non-static method
		
		String userid = "Kiran";	//local variable
		String pass = "1234";
		
		if(userid.equals(username))	
		{
			if(pass.equals(password)) {
				System.out.println("Login successful");
			}
			else
			{
				System.out.println("Invalid password");
			}
		}
		else {
			System.out.println("Invalid username");
		}
	}
	
	public static void main(String[] args) {
		
		String userid = "Kiran";
		String pass = "1234";		
		
		LoginDetails l = new LoginDetails();		//object creation
		l.checkLogin(userid, pass);		//method calling
	}

}
