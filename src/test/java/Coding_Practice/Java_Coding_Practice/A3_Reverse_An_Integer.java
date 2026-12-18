package Coding_Practice.Java_Coding_Practice;

import org.testng.annotations.Test;

public class A3_Reverse_An_Integer {
	
	@Test
	public void reverse_An_Integer()
	{
		int number  = -12345;
		int lastdigit =0;
		int reversenum = 0;
		
		while(number != 0)
		{
			lastdigit = number % 10;
		    reversenum = reversenum * 10 + lastdigit;
			number = number/10;
			
		}
		
		System.out.println("reversenum  = "+reversenum);
		
		
		
		
		
		
		
		
	}
	
	//*****************************Using StringBuilder*******************************************
	
	@Test
	public void reverseInt() 
	{
		
		int intiger = -123456789;
		
		String input = Integer.toString(intiger);
		String input1 = String.valueOf(intiger);
		
		String reversedValue = new StringBuilder(input).reverse().toString();
		System.out.println(reversedValue);
		
	
		
	}
	
	
	// **************Method 1: Using a for loop*****************************

		@Test
		public void reverseInteger() {

			int num = -1234567;
			
			String input = Integer.toString(num);
			String input1 = String.valueOf(num);
			
			String reverse = "";

			for (int i = input.length() - 1; i >= 0; i--) {
				reverse = reverse + input.charAt(i);
				// reverse += input.charAt(i);

			}

			System.out.println(reverse);

			// System.out.println(reverse.equals(input) ? "Palindrome" : "Not Palindrome");
			// System.out.println(input.equals(reverse) ? "Palindrome" : "Not Palindrome");

		}


}
