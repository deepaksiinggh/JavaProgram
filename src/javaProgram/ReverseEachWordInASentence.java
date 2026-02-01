package javaProgram;

public class ReverseEachWordInASentence {

	public static String reverseWord(String data) {
		String word="";
		String result="";
		
		for(int i=0;i<data.length();i++) {
			if(data.charAt(i)!=' ') {
				word=data.charAt(i)+word;
			}else {
				result = result+word+" ";
				word ="";
			}
		}
		return result;
	}
	
	public static void main(String[] args) {
		String name = "java is a good programming language";
		String reverseData = reverseWord(name);
		System.out.println(reverseData);
	}
}
