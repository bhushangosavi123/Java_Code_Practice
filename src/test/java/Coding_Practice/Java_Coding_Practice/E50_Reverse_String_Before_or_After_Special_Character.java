package Coding_Practice.Java_Coding_Practice;

import org.testng.annotations.Test;

public class E50_Reverse_String_Before_or_After_Special_Character {

	@Test
	public void ReverseStringBeforeSpecialCharacter() {


		//***************************** Or Using StringBuilder

		String inp = "raje@eev";

		int posi = inp.indexOf("@");

		String before = inp.substring(0, posi);
		String after = inp.substring(posi + 1);

		String result1 = new StringBuilder(before).reverse() + "@" + new StringBuilder(after).reverse().toString();

		
		System.out.println("Output: " + result1);
		
		
		

		String str = "raje@eev";
		int pos = 0;

		
		String result = "";
		// Find first special character
		for (int i = 0; i < str.length(); i++) {
			if (!Character.isLetterOrDigit(str.charAt(i))) {
				pos = i;
				break;
			}
		}

		

		// Reverse before special character
		for (int i = pos - 1; i >= 0; i--) {
			result = result + str.charAt(i);
		}

		// Keep special character unchanged
		result = result + str.charAt(pos);

		// Reverse after special character
		for (int i = str.length() - 1; i > pos; i--) {
			result = result + str.charAt(i);
		}

		System.out.println("Output : " + result);

		
		
	}

	@Test
	public void ReverseStringAfterSpecialCharacter() {

		String str = "raje@eev";
		int pos = -1;

		// Find last special character
		for (int i = 0; i < str.length(); i++) {
			if (!Character.isLetterOrDigit(str.charAt(i))) {
				pos = i;
			}
		}

		String result = "";

		// Keep characters up to special character unchanged
		for (int i = 0; i <= pos; i++) {
			result = result + str.charAt(i);
		}

		// Reverse characters after special character
		for (int i = str.length() - 1; i > pos; i--) {
			result = result + str.charAt(i);
		}

		System.out.println("Output : " + result);

		// Or **********************Using StringBuilder

		String str2 = "raje@eev";

		int pos2 = str.indexOf("@");

		String before = str.substring(0, pos + 1);
		String after = str.substring(pos + 1);

		String result2 = before + new StringBuilder(after).reverse();

		System.out.println("Output: " + result);
	}

}
