package Coding_Practice.Java_Coding_Practice;

import org.testng.annotations.Test;

public class B11_Palindrome_Check {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String Str = "321madam123";

		boolean ispalindrome = true;

		for (int i = 0; i < Str.length(); i++) {

			if (Str.charAt(i) != Str.charAt(Str.length() - 1 - i)) {

				ispalindrome = false;
				break;
			}

		}

		System.out.println(ispalindrome ? "Palindrome" : "Not Palindrome");

	}

//**********************      Method 2     *************************//
	@Test
	public static void StringBuilder() {
		String s = "madam";
		String rev = new StringBuilder(s).reverse().toString();
		System.out.println(s.equals(rev) ? "Palindrome" : "Not Palindrome");
	}

//**********************      Method 3     *************************//

	@Test
	public void usingforloop() {
		String inp = "jimadamij";

		String rvs = "";

		for(int i = inp.length() - 1; i >= 0; i--) {

			rvs = rvs + inp.charAt(i);
		}

		System.out.println(rvs);

		if (inp.equals(rvs)) {
			System.out.println("Ispalindrome");
		} else {

			System.out.println("NotPalindrome");
		}
	}

	@Test
	public void PalindromeCheckAndReturnCount() {

		// identify palindrome texts, return the count
		String inp = "Hello Madam, Good Noon. I am coming from level 2 to cover your radar";

		String input = inp.replaceAll("[^a-zA-Z0-9 ]", "");

		String[] arr = input.split(" ");

		int count = 0;
		for (String word : arr) {
			String rev = new StringBuilder(word).reverse().toString();

			if (word.equalsIgnoreCase(rev)) {
				count++;
				System.out.print("word is - " + word + " : " + count);
				System.out.println();

			}

		}
		
		System.out.println("Total Count : " + count);

	}
}
