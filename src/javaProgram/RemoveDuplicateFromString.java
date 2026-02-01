package javaProgram;

public class RemoveDuplicateFromString {

	public static String removeDupli(String data) {
		String unique = "";
		for(int i=0;i<data.length();i++) {
			if(unique.indexOf(data.charAt(i))==-1) {
				unique+=data.charAt(i);
			}
		}
		return unique;
	}
	
	public static void main(String[] args) {
		
		String name = "deepak";
		String result = removeDupli(name);
		System.out.println(result);
	}
}
