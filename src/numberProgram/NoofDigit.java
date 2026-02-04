package numberProgram;

public class NoofDigit {
	public static int getDigits(int num) {
		int digit =0;
		
		if(num==0) return 1;
		while(num!=0) {
			num=num/10;
			digit++;
		}
		return digit;
	}

	public static void main(String[] args) {
		int num =0;
		System.out.println(getDigits(num));
	}
}
