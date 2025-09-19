package com.strings;

import java.util.Scanner;

// Impl prg to read str and print char and corresponding index value.

public class Program1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String s = sc.nextLine();
		
		System.out.println(s);
		
		for(int i = 0 ; i < s.length() ;i++)
		{
			System.out.println(s.charAt(i) + "  " + i);
		}
		

	}

}
