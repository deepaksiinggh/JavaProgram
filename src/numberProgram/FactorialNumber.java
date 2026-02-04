package numberProgram;

public class FactorialNumber {
	
	public static int showFactorial(int num ) {
		int fibbonacy = 1;
		for(int i=1;i<=num;i++) {
			fibbonacy = fibbonacy*i;
		}
		return fibbonacy;
	}

	public static void main(String[] args) {
		int num =5;
		System.out.println(showFactorial(num));

	}

}
