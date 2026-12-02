/*1.Write a Java program to check whether a given number is an Automorphic Number or not using a loop.

An Automorphic Number is a number whose square ends with the same digits as the original number.
INPUT: 25
OUTPUT:Square = 625
25 is an Automorphic Number*/
package com;

import java.util.Scanner;
public class AutomorphicNumber {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number to check whether Automorphic number or not");
		int no = sc.nextInt();
		int square = no*no;
		 
		int temp1= no;
		int temp2= square;
		
		boolean status = true; 
		
		while(temp1>0 && status == true) {
		int digit1=	temp1 % 10;
		int digit2= temp2%10;
		
		if(digit1 != digit2) {
			status = false;
		}
		temp1= temp1/10;
		temp2 = temp2/10;
			
		}
		
		if (status) {
			System.out.println("square of the number number is: "+square);
			System.out.println(" Entered number '"+no+"' is Automorphic Number");
		}else {
			System.out.println("square of the number number is: "+square);
			System.out.println(" Given number is not a automorphic Number");
		}

		
 
	}

}
