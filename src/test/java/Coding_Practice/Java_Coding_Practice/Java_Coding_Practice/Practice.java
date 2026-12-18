package Coding_Practice.Java_Coding_Practice.Java_Coding_Practice;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Practice {

	public static void main(String[] args) {

		String inp = "raje@eev";
		
		int ind = inp.indexOf("@");
		
		String first = inp.substring(0,ind);
		String second = inp.substring(ind + 1);
		
		String word = new StringBuilder(first).reverse().toString() + "@" + second;
	
		System.out.println(word);
	}

}