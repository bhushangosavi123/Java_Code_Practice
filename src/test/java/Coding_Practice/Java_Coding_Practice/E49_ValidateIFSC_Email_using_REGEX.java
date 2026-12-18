package Coding_Practice.Java_Coding_Practice;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.testng.annotations.Test;

public class E49_ValidateIFSC_Email_using_REGEX {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String ifsc = "SBIN0001234";
		String regex = "^[A-Z]{4}0[A-Z0-9]{6}$";

		if (ifsc != null && ifsc.matches(regex)) {
			System.out.println("Valid IFSC Code");
		} else {
			System.out.println("Invalid IFSC Code");
		}

		Pattern pattern = Pattern.compile("^[A-Z]{4}0[A-Z0-9]{6}$");

		Matcher matcher = pattern.matcher(ifsc);

		System.out.println(matcher.matches());  //Prints True or False 
	}

	@Test
	public void validat_email() {
		String email = "test@gmail.com";
		String regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9]+\\.[A-Za-z0-9]{2,}$";

		// {4} means : exactly 4 characters

		// ^ means : Start of string
		// $ means : End of string

		// . means : Any single character
		// Example : A.Z matches A5Z, APZ, A@Z

		// \\. means : Literal dot (.)
		// Example : gmail\\.com matches gmail.com only

		// + means : One or more occurrences
		// Example : A+ matches A, AA, AAA

		// * means : Zero or more occurrences
		// Example : A* matches "", A, AA, AAA

		// {2,} means: At least n occurrences
		// Example : [A-Z]{2,} matches AB, ABC, ABCD

		// {n,m} means : Minimum n and Maximum m occurrences
		// Example : [A-Z]{2,5} matches AB, ABC, ABCD, ABCDE

		// \\d means : Any digit
		// Example : 0-9

		// \\D means : Any non-digit
		// Example : A, %, #

		// \\w means : Word character
		// Example : A-Z, a-z, 0-9, _

		// \\W means : Non-word character
		// Example : @, #, %, space

		// \\s means : Whitespace character
		// Example : Space, tab, newline

		// \\S means : Non-whitespace character
		// Example : A, 1, @

		if (email != null && email.matches(regex)) {
			System.out.println("Valid email ");
		} else {
			System.out.println("Invalid email ");
		}

	}

}
