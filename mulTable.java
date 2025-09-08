package com.codegnan.Loop;

import java.util.*;

public class mulTable {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a number");
		int number = s.nextInt();
		for (int i=1; i<=10; i++) {
			System.out.println(number+" * "+i+" = "+i*number);
		}
		s.close();
	}

}
