package javaProgram;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

public class Sample {


	public static void main(String[] args) {
		int[] a = {1, 2, 3};
        int[] b = {4, 5, 6};

        int[] c = new int[a.length + b.length];
        int index=0;
        
        for(int i=0;i<=a.length-1;i++) {
        	c[index++]=a[i];
        }
        
        for(int i=0;i<=b.length-1;i++) {
        	c[index++] =b[i]; 
        }
        
        for(int val:c) {
        	System.out.println(val);
        }
	}
	
}
