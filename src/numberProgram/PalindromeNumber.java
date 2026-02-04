package numberProgram;

public class PalindromeNumber {
	
	public static int reverseNum(int num) {
		int reverseNums=0;
		
		while(num!=0) {
			int digit = num%10;
			reverseNums = reverseNums*10+digit;
			num=num/10;
		}
		return reverseNums;

	}
		
	

	public static void main(String[] args) {
		int num =123321;
		int reverse = reverseNum(num);
		
		if(num==reverse) {
			System.out.println("it is a polindrome");
		}else {
			System.out.println(" it is not polindrome");
		}

	}

}
