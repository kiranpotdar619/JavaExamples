package Encapsulation;

public class Bank {
   
		private int id;      
		private String name;      
		private double amount;      
		
		//public getter and setter methods      
		   		    
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {      
		    return name;      
		}  
		public void setName(String name) {      
		    this.name = name;      
		}      
		
		public double getAmount() {      
		    return amount;      
		}      
		public void setAmount(double amount) {      
		    this.amount = amount;      
		}      
    
		public static void main(String[] args) {      
		       
		    Bank b=new Bank();       //creating object of Account class  
		    //setting values through setter methods      
		     b.setId(741);
		     b.setName("Kiran");
		     b.setAmount(5976.00);
		    //getting values through getter methods      
		    System.out.println("Id : "+b.getId()+"\nName : "+b.getName()+"\nAmount : "+b.getAmount());      
		      
		}   
}
