package com.javaintro;



public class DataTypesDemo {
	int EmployeeId;
	short age;
	double EmployeeSalary;
	char grade;
	float YearsOfExperience;
	boolean Employeeisactive;
	short NumberOfLeaves;
	long PhoneNumber;
	
	void display() {
		System.out.println("EMPLOYEE ID : "+EmployeeId);
		System.out.println("age : "+age);
		System.out.println("EMPLOYEE SALARY : "+EmployeeSalary);
		System.out.println("GRADE : "+grade);
	    System.out.println("EXPERIENCE : "+YearsOfExperience);
		System.out.println("EMPLOYEE IS ACTIVE : "+Employeeisactive);
		System.out.println("NUMBER OF LEAVES : "+NumberOfLeaves);
		System.out.println("PHONE NUMBER : "+PhoneNumber);
		System.out.println("***************************");
	}
	
	
	public static void main(String[] args) {
	DataTypesDemo d1= new DataTypesDemo();
	
	 d1.EmployeeId = 45;
	 d1.age = 25;
	 d1.EmployeeSalary  = 40000;
	 d1.grade = 'A';
	 d1.YearsOfExperience = 2.5F;
	 d1.Employeeisactive = true;
	 d1.NumberOfLeaves = 3;
	 d1.PhoneNumber = 9965628232L;
			 
			 d1.display();
			 
     DataTypesDemo d2= new DataTypesDemo();
				
	d2.EmployeeId = 23;
	d2.age = 21;
	d2.EmployeeSalary  = 50000;
	d2.grade = 'A';
	d2.YearsOfExperience = 1.5F;
	 d2.Employeeisactive = true;
	 d2.NumberOfLeaves = 3;
     d2.PhoneNumber = 9699445965L;
					 
			d2.display();
	
	

	}

}
