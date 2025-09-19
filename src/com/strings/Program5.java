package com.strings;

import java.util.Arrays;
import java.util.Scanner;

//Impl prg to sort all the characters in asc/desc order. 
public class Program5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String s = sc.nextLine();
		
		System.out.println(s);
		
		char[] ch = s.toCharArray();
		
		Arrays.sort(ch);
		
		String ss = new String(ch);
		
		System.out.println(ss);
		
	}

}
