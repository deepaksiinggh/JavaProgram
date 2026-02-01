package javaProgram;

public class CheackPolindrome {

	public static boolean isPolindrome(String data) {
		int i=0;
		int last =data.length()-1;
		while(i<last) {
			if(data.charAt(i)==data.charAt(last)) {
				i++;
				last--;
			}else {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		String name ="Madam";
        boolean polindrome = isPolindrome(name);
        if(polindrome) 
        	System.out.println(name + " is polindrome");
        else
        	 System.out.println(name+ " is not polindrome");
	}

}
