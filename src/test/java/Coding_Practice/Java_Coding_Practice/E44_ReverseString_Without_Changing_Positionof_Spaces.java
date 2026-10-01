package Coding_Practice.Java_Coding_Practice;

public class E44_ReverseString_Without_Changing_Positionof_Spaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Original: I am a tester
		// Reversed: r et s etamaI

		String str = "I am a tester";

		char[] arr = str.toCharArray();
		int left = 0;
		int right = arr.length - 1;

		while (left < right) {
			// Skip spaces on the left
			if (arr[left] == ' ') {
				left++;
				//continue;
			}
			// Skip spaces on the right
			else if (arr[right] == ' ') {
				right--;
				//continue;
			}
			else {

			// Swap non-space characters
			char temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;

			left++;
			right--;
			}
		}

		System.out.println("Original: " + str);
		System.out.println("Reversed: " + String.valueOf(arr));
		System.out.println("Original1: " + new String (arr));
	}

}
