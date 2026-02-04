package practice;
import java.util.LinkedHashMap;

import javaProgram.OccuranceOfCharecter;



public class Practice {
	public static LinkedHashMap<Character,Integer > findDuplicateCharecter(String data) {
		 LinkedHashMap<Character,Integer> map = new LinkedHashMap<Character, Integer>();
		 char[] charecter = data.toCharArray();
		 for(char c: charecter) {
			 if(c==' ') continue;
			 if(map.containsKey(c)) {
				 map.put(c, map.get(c)+1);
			 }else {
				 map.put(c, 1);
			 }
			 
		 }
		return map;
	}
	public static void main(String[] args) {
     String name = "Deepak is a good boy and his fabourite programming language is Java";
     LinkedHashMap<Character, Integer> result =findDuplicateCharecter(name);
    
     result.forEach((key,value)->System.out.println(key +" " + value));
     
		
	}

}
