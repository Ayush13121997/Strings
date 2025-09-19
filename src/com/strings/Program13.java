package com.strings;

import java.util.StringTokenizer;

//Impl prg to reverse even/odd length words.

public class Program13 {
	
	public static void main(String[] args)
	{
		String s = "the quick brown fox jumps over lazy dog";
		
		StringTokenizer st = new StringTokenizer(s);
		
		while(st.hasMoreTokens())
		{
			String token = st.nextToken();
			
			if(token.length() % 2 == 0)
			{
				System.out.print(new StringBuffer(token).reverse()+ " ");
			}
			else
			{
				System.out.print(token + " ");
			}
		}
	}

}
