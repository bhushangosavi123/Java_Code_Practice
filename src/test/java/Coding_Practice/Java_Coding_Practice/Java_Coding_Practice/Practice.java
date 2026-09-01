package Coding_Practice.Java_Coding_Practice.Java_Coding_Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public class Practice{
	
	public static void main (String[] args)
	{
		
		String input = "my name is a Bhushan";
		
		String[] arr = input.split(" ");
		
		
		StringBuilder sb = new StringBuilder();
		for(String word : arr)
		{
			
			if(word.length() >=2)
			{
				
				word = word.substring(0,1) + Character.toUpperCase(word.charAt(1)) + word.substring(2);
				
				
			}
			
			sb.append(word).append(" ").toString();
			
		}
		
		System.out.println(sb);
}}