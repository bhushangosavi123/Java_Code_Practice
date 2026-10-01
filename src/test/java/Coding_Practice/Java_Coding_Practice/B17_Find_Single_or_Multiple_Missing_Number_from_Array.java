package Coding_Practice.Java_Coding_Practice;

import java.util.HashSet;

import org.testng.annotations.Test;

public class B17_Find_Single_or_Multiple_Missing_Number_from_Array {

	@Test
	public void missingnumber_from_array() {
		int[] array = { 1, 2, 4, 5, 6 };

		int Totalnumbers = 6;

		int totalsumofarray = Totalnumbers * (Totalnumbers + 1) / 2;

		// Formula:- totalsumofarray = n * (n+1)/2 is used to calculate the sum of
		// natural numbers from 1 to n.

		System.out.println("totalsumofarray " + totalsumofarray);

		int sumofarray = 0;

		for (int i = 0; i < array.length; i++) {

			sumofarray = sumofarray + array[i];

		}

		System.out.println("sumofarray " + sumofarray);

		System.out.println("Missing number is " + (totalsumofarray - sumofarray));

	}

	
	//Find Multiple missing numbers 
	@Test
	public void multiplemissingnumber_from_array() {
		int[] arr = { 1, 2, 4, 6, 7, 9 }; // Example array

		int n = 9;

		HashSet<Integer> set = new HashSet<>();

		for (int num : arr) {

			set.add(num);

		}

		System.out.print("Missing Numbers are : ");
		for (int i = 1; i <= 9; i++) {

			if (!set.contains(i)) {

				System.out.print(i + " ");
			}

		}

	}
}
