package javaProgram;

public class CountNumberOFWord {

	public static int countNumberOfWord(String data) {
		int count =0;
		for(int i=0;i<data.length();i++) {
			if(data.charAt(i)==' '&& data.charAt(i+1)!=' ') {
				count++;
			}
		}
		return count;
	}
	
	public static void main(String[] args) {
		String name = " Deepak is a good boy ";
        int wordCount = countNumberOfWord(name.trim());
        System.out.println(wordCount);
	}

}
