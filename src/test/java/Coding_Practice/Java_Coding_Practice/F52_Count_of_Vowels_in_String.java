package Coding_Practice.Java_Coding_Practice;

import org.testng.annotations.Test;

public class F52_Count_of_Vowels_in_String {

	@Test
	public void count_occuerences_of_vowels() {
		String input = "Selenium Java Python Selenium Java";

		int count = 0;
		
		char arr[] = input.toLowerCase().toCharArray();

		for (char ch : arr) {
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') 
			{
				System.out.print(ch + " ");
				count++;
			}
		}

		System.out.println("\nTotal vowels: " + count);

	}

}
