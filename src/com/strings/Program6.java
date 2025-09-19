package com.strings;

import java.util.Arrays;

// Impl prg to check whether the given strs are anagrams or not. 

public class Program6 {

	public static void main(String[] args) {
		
		String s1	= "care";
		
		String s2	= "race";
		
		String s3	= "cary";
		
		char[] ch1 = s1.toCharArray();
		
		char[] ch2 = s2.toCharArray();
		
		char[] ch3 = s3.toCharArray();
		
		Arrays.sort(ch1);
		
		Arrays.sort(ch2);
		
		Arrays.sort(ch3);
		
		System.out.println(Arrays.equals(ch1, ch2));
		
		System.out.println(Arrays.equals(ch2, ch3));
		
	}

}
