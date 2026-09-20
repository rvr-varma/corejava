package com.javaintro;

public class MethodsDemo1 {

	static void  addition(int a,int b) { 
		 int result = a+b;
		System.out.println("addition =  "+result);
		substraction (result,10);
	}
	
	static void substraction(int a,int b) {
		int result = a -b;
		System.out.println("substraction = "+result);
		multiplication(result,2);
	}
	
	static int multiplication(int a,int b) {
		int result = a*b;
		return result;
		
	}
	
	public static void main(String[] args) {
        addition (20,20);         
		
	}

}
