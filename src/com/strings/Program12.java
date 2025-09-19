package com.strings;

import java.util.StringTokenizer;

//Impl prg to reverse alternative words.

public class Program12 {

	public static void main(String[] args) {

		String s = "the quick brown fox jumps over lazy dog";

		StringTokenizer st = new StringTokenizer(s);

		int i = 0;

		while (st.hasMoreTokens()) {
			if (i % 2 == 0) {
				System.out.print(st.nextToken()+ " ");

			} else {
				System.out.print(new StringBuffer(st.nextToken()).reverse() + " ");
			}
			i++;
		}
	}

}
