package numberProgram;

public class Fibbonacci {
	
	public static void fibbonacci(int num ) {
		int previous =0;
		int next =1;
		
		for(int i =0;i<=num;i++) {
			System.out.println(previous);
			int sum =previous+next;
			previous=next;
			next=sum;
			
		}
		
	}

	public static void main(String[] args) {
		
		int num =5;
		fibbonacci(num);

	}

}
