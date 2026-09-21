package com.javaintro;

public class BugTracker {
	int bugId;
	String applicationName;
	String bugTitle;
	String severity;
	String priority;
	String status;
	String assignedDeveloper;
	
	
	 int getBugId() {
		return bugId;
	}
	
	 String getApplicationName() {
		 return applicationName;
	 }
	 
	 String getBugTitle() {
		 return bugTitle;
	 } 
	 
	 String getSeverity() {
		 return severity;
	 }
	 
	 String getPriority() { 
		 return priority;
	 }
	 
	 String getStatus() {
		 return status;
	 }
	 
	 String getAssignedDeveloper() {
		 return assignedDeveloper;
	 }
	 
	 String updateStatus(String newStatus) {
		
		 return status = newStatus;
	 }
	 
	 void assignToDeveloper (int bugid,String developerName) {
		
		 assignedDeveloper = developerName;
		updateStatus("In Development");
		
	 }
	 
	 void displayBugSummary() { 
		 System.out.println("******      BUG SUMMARY      ******");
		 System.out.println(" BUG ID             : "+ getBugId());
		 System.out.println(" APPLICATION NAME   : "+getApplicationName());
		 System.out.println(" BUG TITLE          : "+getBugTitle());
		 System.out.println(" BUG SEVERITY       : "+getSeverity());
		 System.out.println(" BUG PRIORITY       : "+getPriority());
		 System.out.println(" BUG STATUS         : "+getStatus());
		 System.out.println(" ASSIGNED DEVELOPER : "+getAssignedDeveloper()); 
	 }
	 
	public static void main(String[] args) {
		

		 BugTracker b1 = new BugTracker();
			b1.bugId = 101;
			b1.applicationName = "E-Commerce App";
			b1.bugTitle = "Login button not working";
			b1.severity = "High";
			b1.priority = "High";
			b1.status = "Open";
			
	      b1.assignToDeveloper(102,"Raja");
			b1.displayBugSummary();

		
		BugTracker b2 = new BugTracker();
		b2.bugId = 104;
		b2.applicationName = " Banking App";
		b2.bugTitle = "Incorrect balance showing ";
		b2.severity = "Critical";
		b2.priority = "High";
		b2.status = "Open";
		
		b2.assignToDeveloper(104,"Varma");
		b2.displayBugSummary();

		
		
	}

}
