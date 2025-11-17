package example2;

//else- if
public class Grade {

	public static void main(String[] args) {
		
		int marks = 60;		//local variable
		
		if(marks>=90) {
			System.out.println("Grade A");
		}
		else if(marks>=70 && marks<90){
			System.out.println("Grade B");
		}
		else if(marks>=50 && marks<70){
			System.out.println("Grade C");
		}
		else if(marks>=35 && marks<50){
			System.out.println("Grade D");
		}
		else{
			System.out.println("Fail..");
		}
	}

}
