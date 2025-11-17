package OOPs;


class Bank{
	double rateOfInt() {
		return 5;
	}
}
class SBI extends Bank{
	double rateOfInt() {			//Method override
		return 10;
	}
}
class ICICI extends Bank{
	double rateOfInt() {
		return 16.6;				//Method override
	}
}

public class MethodOverriding {

	public static void main(String[] args) {
		Bank bk=new Bank();			//object of bank class	
		SBI sbi=new SBI();			//object of sbi class	
		
		System.out.println(sbi.rateOfInt());	
		
		ICICI ic = new ICICI();		//object of bank class	
		
		System.out.println(ic.rateOfInt());
		System.out.println(bk.rateOfInt());

	}

}
