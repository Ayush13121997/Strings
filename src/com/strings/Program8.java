package com.strings;

// Impl prg to check whether the given str is pangram or not. 

public class Program8 {

	public static void main(String[] args) {
		
		String s = "the quick brown fox jumps over lazy dog"; 
		
		//String s ="hgggkb";
		
		boolean flag = true;
		
		for(int i = 'a' ; i<='z' ; i++)
		{
			if(s.indexOf(i)< 0)
			{
				flag = false;
				
				break;
			}
		}
		
		System.out.println(flag);
		
	}

}
