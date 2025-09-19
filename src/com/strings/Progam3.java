package com.strings;

//Impl prg to print vowels/consonants present in the given str. 

import java.util.Scanner;

public class Progam3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		String s= sc.nextLine();
		
		for(int i =0 ; i< s.length();i++)
		{
			char ch = s.charAt(i);
			
			if(ch=='a' || ch=='e' || ch =='i' || ch == 'o' || ch =='u')
			{
				System.out.println(ch);
			}
		}
		
	}

}
