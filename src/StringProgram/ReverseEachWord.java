package StringProgram;

public class ReverseEachWord {
	
	public static String reverseWord(String str) {
		str=str.trim();
		
		String sentence = "";
		String word ="";
		
		for(int i=str.length()-1;i>=0;i--) {
			if(str.charAt(i)!=' ') {
				word+=str.charAt(i);
			}else {
				sentence+=word+" ";
				word="";
			}
			
		}
		sentence+=word;
		return sentence;
	}
	
	
	public static void main(String[] args) {
		String name ="Deepak is a good boy";
		System.out.println(reverseWord(name));
	}
}
