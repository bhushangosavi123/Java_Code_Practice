package Coding_Practice.Java_Coding_Practice;

public class E45_reverse_the_first_and_last_digits_of_a_number_without_converting_into_string {

	public static void main(String[] args) {

		// 45. Reverse the first and last digits of a number (without converting it into
		// a string).” (GlobalLogic)

		int num = 12345; // Example number

		// Step 1: Extract first and last digits
		int lastDigit = num % 10;

		System.out.println("lastDigit " + lastDigit);
		
		
		int temp = num;
		while (temp >= 10) {
			temp = temp / 10;
		}
		int firstDigit = temp;

		System.out.println("firstDigit " + firstDigit);

		// Step 2: Count total digits
		int digits = (int) Math.log10(num) + 1;

		// Step 3: Remove first and last digits
		int middlePart = num % (int) Math.pow(10, digits - 1); // remove first digit
		middlePart /= 10; // remove last digit

		// Step 4: Construct new number with swapped digits
		int newNum = lastDigit * (int) Math.pow(10, digits - 1) + middlePart * 10 + firstDigit;

		System.out.println("Original number: " + num);
		System.out.println("After swapping first and last digits: " + newNum);

		// *******************************************************************************************

	}
		public static void main2(String[] args) 
		{
		int num1 = 12345; // Example number

		int temp1 = num1;
		int digits1 = 0;

		// Step 1: Find first digit and count digits
		while (temp1 > 0) {
			digits1++;
			temp1 = temp1 / 10;
		}

		int pow = (int) Math.pow(10, digits1 - 1);
		int firstDigit1 = num1 / pow;
		int lastDigit1 = num1 % 10;

		
		
		
		// Step 2: Remove first and last digits
		int middlePart1 = num1 % pow; // remove first digit
		middlePart1 = middlePart1/10; // remove last digit

		// Step 3: Rebuild number with swapped digits
		int newNum1 = lastDigit1 * pow + middlePart1 * 10 + firstDigit1;

		System.out.println("Original number: " + num1);
		System.out.println("After swapping first and last digits: " + newNum1);
	}

}
