package com.codegnan.Loop;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		
		int number = sc.nextInt();
		
		int reversedNumber = 0;
		while(number != 0) {
			int remainder = number % 10;
			reversedNumber = reversedNumber * 10 + remainder;
			number/=10;
		}
		System.out.println("Reverse of Number is");
		if(reversedNumber<0) {
			reversedNumber = -reversedNumber;
		}
		System.out.println(reversedNumber);
		sc.close();
	}

}
