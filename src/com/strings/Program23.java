package com.strings;

import java.util.Scanner;

//Impl prg to convert the given integer value into english word. 

public class Program23 {

	public static void main(String[] args) {

		try (Scanner sc = new Scanner(System.in)) {

			String s = sc.nextLine();

			for (int i = 0; i < s.length(); i++) {
				char c = s.charAt(i);

				switch (c) {

				case '0':
					System.out.print("zero");

					break;

				case '1':

					System.out.print("one ");

					break;

				case '2':

					System.out.print("two ");

					break;

				case '3':

					System.out.print("three ");

					break;

				case '4':

					System.out.print("four ");

					break;

				case '5':

					System.out.print("five ");

					break;

				case '6':

					System.out.print("six ");

					break;

				case '7':

					System.out.print("seven ");

					break;

				case '8':

					System.out.print("eight ");

					break;

				case '9':

					System.out.print("nine ");

					break;

				}
			}

		}

	}

}
