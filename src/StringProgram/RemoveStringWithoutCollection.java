package StringProgram;

public class RemoveStringWithoutCollection {

	
	public static String removeDuplicateChar(String str) {
		String unique = "";
		for(int i=0;i<str.length();i++) {
			if(unique.indexOf(str.charAt(i))<=-1) {
				unique+=str.charAt(i);
			}
		}
		
		return unique;
	}
	
	public static void main(String[] args) {
		String data ="Deepak";
		String uniqueChar = removeDuplicateChar(data);
		System.out.println(uniqueChar);
	}
}
