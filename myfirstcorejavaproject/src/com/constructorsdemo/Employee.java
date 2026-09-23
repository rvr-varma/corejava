package com.constructorsdemo;

public class Employee {
	static int id;
	String name;
	int salary;
	
	Employee (String name,int salary){
		this.name= name;
		this.salary = salary;
		id++;
	
	}
	
	void display () {
		System.out.println("employee name : "+id);
		System.out.println("employee name : "+name);
		System.out.println("employee name : "+salary);
	}
	

	public static void main(String[] args) {
 Employee e1 = new Employee("raja",40000);
 e1.display();
 Employee e2 = new Employee("ravi",60000);
 e2.display();
	}

}
