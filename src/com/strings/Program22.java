package com.strings;

import java.util.Scanner;

// Impl prg to remove special characters present in the given str. 

public class Program22 {

	public static void main(String[] args) {
		
		try (Scanner sc = new Scanner(System.in)) {
			
			String s = sc.nextLine();
			
			String ss = "";
			
			for( int i = 0 ; i < s.length() ; i++)
			{
				char ch = s.charAt(i);
				
				if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9'))
				{
					ss = ss +  ch;
				}
			}
			
			System.out.println(ss);
			
		}

	}

}
