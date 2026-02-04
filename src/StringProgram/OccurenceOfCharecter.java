package StringProgram;

import java.util.LinkedHashMap;

public class OccurenceOfCharecter {

	public static LinkedHashMap<Character, Integer> noOfRepeatedCharecter(String data){
		char[] charStr = data.toCharArray();
		LinkedHashMap<Character, Integer> keyValue = new LinkedHashMap<Character, Integer>();
		for(char c :charStr) {
			if(c ==' ') continue;
			if(keyValue.containsKey(c)) {
				keyValue.put(c, keyValue.get(c)+1);
			}else {
				keyValue.put(c, 1);
			}
		}
		return keyValue;
	}
	
	 
	
	public static void main(String[] args) {
		String str = "Deepak is a good boy";
		LinkedHashMap<Character, Integer> value1 = noOfRepeatedCharecter(str);
		// print keys
		for(Character key : value1.keySet()) System.out.print(key+" ");
		
		//print values
		for(Integer value : value1.values()) System.out.print(value+" ");
		
		//print key value pair
		value1.forEach((key,value)->System.out.println(key + " "+ value));
		
		//print repeated character only
		value1.entrySet().stream().filter(e->e.getValue()>1).forEach(e-> System.out.println(e.getKey()));
	}

}
