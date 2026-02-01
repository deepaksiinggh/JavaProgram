package arrayProgram;

public class PrintUniqueElementInArray {

	
	
	
	
	
	
	
	public static void main(String[] args) {
		int index =0;
		int [] arr = {3,4,4,5,6,6,8,9,9};
		for(int i=1;i<arr.length;i++) {
			
			if(arr[index]!=arr[i]) {
				index=index+1;
				arr[index]=arr[i];
			}
		}
	
		
		for(int i=0;i<index;i++) {
			System.out.println(arr[i]);
		}
		
		
		
		}
	}

