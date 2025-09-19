package com.strings;

//Impl prg to reverse the entire sentence. 

public class Program10 {

	public static void main(String[] args) {

		String s = "the quick brown fox jumps over lazy dog"; 
		
		StringBuffer reverse = new StringBuffer(s).reverse();
		
		System.out.println(reverse);
		
	}

}
