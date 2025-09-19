package com.strings;

import java.util.Scanner;

//Impl prg to convert lower case chars to upper case and vice versa (swapcase). 

public class Program21 {

	public static void main(String[] args) {
		
		try (Scanner sc = new Scanner(System.in)) {
			
			String s = sc.nextLine();
			
			String ss = "";
			
			for(int i = 0 ; i < s.length() ; i++)
			{
				char ch = s.charAt(i);
				
				if( ch >= 'a' && ch <= 'z')
				{
					ss = ss +  (char)(ch-32);
				}
				
				if( ch >= 'A' && ch <= 'Z')
				{
					ss = ss +  (char)(ch+32);
				}
			}
			
			System.out.println(ss);
			
		}

	}

}
