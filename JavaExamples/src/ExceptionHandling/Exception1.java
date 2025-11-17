package ExceptionHandling;

public class Exception1 {

	  public static void driving(int age) throws Exception {
	        if (age < 18) {
	            throw new Exception("Age is not valid. Please enter age above 18.");
	        }
	        System.out.println("Age is valid: " + age);
	    }

	    public static void main(String[] args) {
	        try {
	        	driving(18);
	        	driving(30);
	        	driving(-5);
	        } catch (Exception e) {
	            System.out.println("Exception caught: " + e.getMessage());
	        }
	        finally {
	        	System.out.println("Finally block executed.");
	        }
	    }
}
