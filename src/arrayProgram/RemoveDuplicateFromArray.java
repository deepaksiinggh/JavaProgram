package arrayProgram;

import java.util.LinkedHashSet;

public class RemoveDuplicateFromArray {

	public static LinkedHashSet<Integer> removeDuplicate(int[] arr) {
		LinkedHashSet<Integer> uniqueData = new LinkedHashSet<Integer>();
		for(int i=0;i<arr.length;i++) {
			uniqueData.add(arr[i]);
		}
		return uniqueData;
	}
	public static void main(String[] args) {
		int [] arr = {4,6,2,3,4,5,7,9,8,9,7,6,5};
      LinkedHashSet< Integer> data = removeDuplicate(arr);
      for(Integer val :data) {
    	  System.out.println(val);
      }
	}

}
