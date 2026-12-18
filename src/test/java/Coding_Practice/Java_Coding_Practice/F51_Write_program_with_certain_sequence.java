package Coding_Practice.Java_Coding_Practice;

public class F51_Write_program_with_certain_sequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Java program to generate the sequence 100, 10, 90, 20, 80, 30 using inputs 100 and 10
		
		int a = 100;
		int b = 10;

		for (int i = 0; i < 6; i++) {

		    if (i % 2 == 0) {
		        System.out.print(a + " ");
		        a = a - 10;
		    } else {
		        System.out.print(b + " ");
		        b = b + 10;
		    }
		}

	}

}
