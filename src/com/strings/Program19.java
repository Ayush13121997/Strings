package com.strings;

import java.util.Scanner;

//Impl prg to remove duplicate characters from the given str. 
//
//"welcome" ----> "welcom" 
//
//"abcaba" -----> "abc" 

public class Program19 {

	public static void main(String[] args) {
		
		try (Scanner sc = new Scanner(System.in)) {
			
			String s = sc.nextLine();
			
			String ss = "";
			
			for(int i = 0 ; i < s.length() ;i++ )
			{
				if(ss.indexOf(s.charAt(i)) < 0)
				{
					ss = ss + s.charAt(i); 
				}
			}
			
			System.out.println(ss);
		}

	}

}
