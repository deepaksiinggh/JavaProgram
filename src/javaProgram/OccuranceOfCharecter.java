package javaProgram;

import java.util.HashMap;
import java.util.Map;

public class OccuranceOfCharecter {
	public static int occuenceNumber(String data,char charecter) {
		int occurence=0;
		for(int i=0;i<data.length();i++) {
			if(data.charAt(i)==charecter) {
				occurence++;
			}
		}
		return occurence;
	}

	public static Map<Character, Integer> usingHashMap(String data) {
		HashMap<Character, Integer> map = new HashMap<>();
		for(int i=0;i<=data.length()-1;i++) {
			char ch = data.charAt(i);
			if(ch==' ') {
				continue;
			}
			if(map.containsKey(ch)) {
				map.put(ch, map.get(ch)+1);
			}else {
				map.put(ch, 1);
			}
		}
		return map;
	}
	
	
	public static void main(String[] args) {
		String name ="lavya patel";
		char ch = 'a';
		int occurence = occuenceNumber(name, ch);
		System.out.println(ch +" occurs " +occurence);

		Map<Character, Integer> data = usingHashMap(name);
		System.out.println(data);
		
	}

}
