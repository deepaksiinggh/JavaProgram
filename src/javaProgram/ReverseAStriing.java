package javaProgram;

public class ReverseAStriing {

	public static String reverseData(String data) {
		StringBuilder reverse = new StringBuilder();
		for(int i=data.length()-1;i>=0;i--) {
			reverse.append(data.charAt(i));
		}
		return reverse.toString();
	}

	
	public static void main(String[] args) {
		String name="Deepak";
		String reverseName = reverseData(name);
		System.out.println(reverseName);
	}
}
