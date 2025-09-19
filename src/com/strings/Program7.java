package com.strings;

//Impl prg to check whether the given str is paliandrome or not. 

public class Program7 {

	public static void main(String[] args) {
		
		String s= "madam";
		
		String ss = new StringBuffer(s).reverse().toString();
		
		System.out.println(s.equals(ss));
	}

}
