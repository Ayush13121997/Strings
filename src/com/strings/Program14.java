package com.strings;

import java.util.StringTokenizer;

//Impl prg to convert every word first char into caps. 

public class Program14 {

	public static void main(String[] args) {
		
		 String s = "the quick brown fox jumps over lazy dog"; 
		 
		 StringTokenizer st =new StringTokenizer(s);
		 
		 StringBuffer sb = new StringBuffer();
		 
		 while(st.hasMoreTokens())
		 {
			 String token = st.nextToken();
			 
			 sb.append(new StringBuffer(token.substring(0, 1).toUpperCase() + token.substring(1)));
			 
			 sb.append(" ");
		 }
		 
		 System.out.println(sb);
		
	}

}
