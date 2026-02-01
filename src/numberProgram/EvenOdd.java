package numberProgram;

public class EvenOdd {

	public static Boolean isEvenOdd(int num) {
		
		if(num<0) throw new IllegalArgumentException("please give a valid number"); 
		return num%2==0;
	}
	
	public static void main(String[] args) {
		int num =2;
		
		if(isEvenOdd(num)) 
			System.out.println(num+ " is even ");
		else 
			System.out.println(num +" is odd");
		
	}
}
