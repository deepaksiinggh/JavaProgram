package numberProgram;

public class CalculateSumOfDigits {
	public static int sumOfDigits(int num) {
		int total=0;
		while(num!=0) {
			int digit = num%10;
			total+=digit;
			num=num/10;
		}
		return total;
	}

	public static void main(String[] args) {
		System.out.println(sumOfDigits(1234));

	}

}
