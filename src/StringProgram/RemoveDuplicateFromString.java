package StringProgram;

import java.util.LinkedHashSet;

public class RemoveDuplicateFromString {
	
	public static String removeDupString(String value) {
	    StringBuilder str = new StringBuilder();
		LinkedHashSet<Character> uniqueCharecter = new LinkedHashSet<Character>();
		
		for(char ch:value.toCharArray()) {
			uniqueCharecter.add(ch);
		}
		
		for(char ch : uniqueCharecter) {
			str.append(ch);
		}
		return str.toString();
	}

	public static void main(String[] args) {
		String name = "Deepak";
		String uniqueName = removeDupString(name);
		System.out.println(uniqueName);

	}

}
