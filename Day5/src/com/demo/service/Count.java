package com.demo.service;

import java.util.Arrays;

public class Count {
	public static int[] CountingSortAscending(int[] arr) {
		int max = findMax(arr);
		int[] count = new int[max+1];
		//count array
		for(int i=0;i<count.length;i++) {
			count[i]=0;
		}
		//count array filled 
		for(int i=0;i<arr.length;i++) {
			int pos = arr[i];
			count [pos]++;
			
		}
		System.out.println("Count Array");
		System.out.println(Arrays.toString(count));
		
		//cummilative sum
		for(int i=1;i<count.length;i++) {
			count[i] = count[i]+count[i-1];
		}
		System.out.println("Cummelative sum");
		System.out.println(Arrays.toString(count));
		
		int[] output=new int[arr.length];
		//output array
		for(int i=0;i<arr.length;i++) {
			int pos=arr[i];
			count[pos]--;
			int idx = count[pos];
			output[idx]=arr[i];
		}
		System.out.println(Arrays.toString(count));
		return output;
		
	}
		//max function
	private static int findMax(int[] arr) {
		int max=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(max<arr[i]) {
				max=arr[i];
			}
		}
		return max;
	}

}
