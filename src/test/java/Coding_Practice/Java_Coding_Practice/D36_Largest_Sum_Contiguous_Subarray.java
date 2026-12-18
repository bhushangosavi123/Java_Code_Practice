package Coding_Practice.Java_Coding_Practice;

import java.util.Arrays;

public class D36_Largest_Sum_Contiguous_Subarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { -2, -3, 4, -1, -2, 1, 5, -3 };
		
		int currentsum = arr[0];
		int maxsum = arr[0];
		
		for(int i = 0; i <arr.length;i++)
		{
			currentsum = Math.max(arr[i] , arr[i] + currentsum);
			maxsum = Math.max(currentsum, maxsum);
		}
		
		System.out.println("Largest Sum = " + maxsum);	
	}

}
