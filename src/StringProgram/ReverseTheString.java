package StringProgram;

public class ReverseTheString {
	
	public static String reverseString(String str) {
		String reverseStr="";
		for(int i=0;i<str.length();i++) {
			reverseStr=str.charAt(i)+reverseStr;
		}
		return reverseStr;
	}

	public static void main(String[] args) {
		System.out.println(reverseString("deepak"));

	}

}
