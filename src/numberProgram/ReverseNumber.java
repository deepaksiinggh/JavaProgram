package numberProgram;

public class ReverseNumber {
	
	public static int reverseNum(int num) {
		int reverseNum = 0;
		
		while(num!=0) {
			int last = num%10;
			reverseNum = reverseNum*10+last;
			num =num/10;
		}
		return reverseNum;
	}

	public static void main(String[] args) {
		int num =1234;
		System.out.println(reverseNum(num));

	}

}
