package com.strings;

import java.util.Scanner;

//Given a string, return the true if that can be typed using letters of alphabet on only 
//one row's of American keyboard like the image below. 
//
// In the American keyboard: 
//
//=> the first row consists of the characters "qwertyuiop", 
//
//=> the second row consists of the characters "asdfghjkl", and 
//
//=> the third row consists of the characters "zxcvbnm". 


public class Program16 {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		String s = sc.nextLine();
		
		String c1="qwertyuiop";
		
		String c2 ="asdfghjkl";
		
		String c3 = "zxcvbnm";
		
		int r1 = 0; int r2=0; int r3=0;
		
		for(int i = 0 ;i <s.length();i++)
		{
			if(c1.contains(s.charAt(i)+""))
			{
				r1++;
			}
			
			if(c2.contains(s.charAt(i)+""))
			{
				r2++;
			}
			
			if(c3.contains(s.charAt(i)+""))
			{
				r3++;
			}
			
		}
		
		System.out.println((r1 == s.length()) || (r2 == s.length())|| (r3 == s.length()));
		
		
	}

}
