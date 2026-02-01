package numberProgram;

public class FindPrimeNumber {

	public static boolean isPrime(int num) {
		
		if(num <0) throw new IllegalArgumentException("please provide valide number");
		if(num ==0 || num ==1) return false;
		for(int i=2;i< Math.sqrt(num);i++) {
			if(num%i==0) return false;
		}
		return true;
	}
	
	public static void main(String[] args) {
		
      int num =2;
      if(isPrime(num)) {
    	  System.out.println(num + " is prime");
      }else {
    	  System.out.println(num +" is not prime");
      }
	}

}
