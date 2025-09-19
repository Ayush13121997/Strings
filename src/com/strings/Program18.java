package com.strings;

import java.util.Scanner;

//Impl prg to return middle char(s). 
//
//-------------------------------------- 
//
//abc ----> b 
//
//abcd ---> bc 
//
//0123 
//
//4 ---> n/2-1 and n/2 
//
//3 ---> n/2 


public class Program18 {

	public static void main(String[] args) {
		
		try (Scanner sc = new Scanner(System.in)) {
			String s = sc.nextLine();
			
			int n = s.length();
			
			System.out.println(n/2);
			
			if(n%2==0)
			{
				System.out.println(s.charAt(n/2 - 1) + "" + s.charAt(n/2));
			}
			else
			{
				System.out.println(s.charAt(n/2));
			}
		}

	}

}
