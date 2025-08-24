package com.project.jdbc.studentManagementSystem;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		StudentManagementDatabase smdb = new StudentManagementDatabase();
		
		  Scanner sc = new Scanner(System.in);
	        while (true) {
	            System.out.println("\n--- Student Management System ---");
	            System.out.println("1. View All Students");
	            System.out.println("2. View Student by ID");
	            System.out.println("3. Add New Student");
	            System.out.println("4. Update Student");
	            System.out.println("5. Delete Student");
	            System.out.println("6. Exit");
	            System.out.print("Enter your choice: ");

	            int ch = sc.nextInt();
	            switch (ch) {
	                case 1: smdb.fetchAllStudents(); 
	                break;
	                case 2: smdb.fetchStudentById(); 
	                break;
	                case 3: smdb.insertStudent(); 
	                break;
	                case 4: smdb.updateStudent(); 
	                break;
	                case 5: smdb.deleteStudent(); 
	                break;
	                case 6:  System.exit(0);
	               
	                default: System.out.println("Invalid choice. Try again.");
	            }
	        }
	    }

	}


