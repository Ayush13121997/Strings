package com.strings;

import java.util.Scanner;

//Rotate String  
//
//Given two strings s and ss, return true if and only if s can become ss after some number of shifts on s. A shift on s consists of moving the leftmost character of s to the rightmost position.  
//
//For example, if s = "abcde", then it will be "bcdea" after one shift. 
//
//s = "abcde" 
//
//"abcde" 
//
//"bcdea" 
//
//"cdeab" 
//
//"deabc" 
//
//"bcdea" ---> true 
//
//"bdcea" ---> false 
//
//"abcdeabcde".contains(ss) 


public class Program17 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String s = sc.nextLine();
		
		String ss = sc.nextLine();
		
		System.out.println((s+s).contains(ss));
		

	}

}
