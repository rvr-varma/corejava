package com.constructorsdemo;

public class CountingObjects {
static int count;

	CountingObjects() {
		count++;
		
		
	}

	public static void main(String[] args) {
		CountingObjects t1 = new CountingObjects();
		CountingObjects t2 = new CountingObjects();
		CountingObjects t3 = new CountingObjects();


 System.out.println("No Of objects created : "+count);
		
	}

}
