package com.project.jdbc.studentManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class StudentManagementDatabase {

		    // Change your DB credentials here
		    String url = "jdbc:mysql://localhost:3306/jan";
		    String user = "root";
		    String password = "abhay2002";
		    Connection con = null;
			String query = null;
			PreparedStatement pstmt = null;
			Scanner sc = null;
			Statement stmt = null;
			ResultSet rs = null;
		      
			
			StudentManagementDatabase() {
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					
					System.out.println("Driver is loaded");
				} catch (ClassNotFoundException e) {	
					e.printStackTrace();
				}
				
				try {
					con = DriverManager.getConnection(url, user, password);
					System.out.println("Connection is established.");
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		    
		   void  fetchAllStudents()
		   {
			   query = "SELECT * FROM STUDENTS";
			  try {
				stmt = con.createStatement();
				ResultSet rs = stmt.executeQuery(query);
				while (rs.next()) {
					System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3)+" "+rs.getString(4));
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		    	
		    }
		   
		   void fetchStudentById()
		   {
			   try {
			  query = "SELECT * FROM students WHERE id = ?";	
			  pstmt = con.prepareStatement(query);
			  sc = new Scanner(System.in);	
			  System.out.print("Enter Student ID: ");
		      int id = sc.nextInt();
		      pstmt.setInt(1, id);
	            ResultSet rs = pstmt.executeQuery();
	            if (rs.next()) {
	                System.out.println("ID: " + rs.getInt("id") +
	                        ", Name: " + rs.getString("name") +
	                        ", Age: " + rs.getInt("age") +
	                        ", Grade: " + rs.getString("grade"));
	            } else {
	                System.out.println("No student found with that ID.");
	            }
		     
			   } catch (SQLException e) {
				   e.printStackTrace();
			   }
		        
			   
		   }
		   
		   void insertStudent()
		   {
			  try {
			    query = "INSERT INTO students (name, age, grade) VALUES (?, ?, ?)";
			    pstmt = con.prepareStatement(query);
			    sc = new Scanner(System.in);
			    System.out.print("Enter Student ID: ");
		        int id = sc.nextInt();
			    System.out.print("Enter Name: ");
		        String name = sc.next();
		        System.out.print("Enter Age: ");
		        int age = sc.nextInt();
		        sc.nextLine();
		        System.out.print("Enter Grade: ");
		        String grade = sc.next();
		        pstmt.setString(1, name);
	            pstmt.setInt(2, age);
	            pstmt.setString(3, grade);
	            int row = pstmt.executeUpdate();
	            if (row > 0)
	                System.out.println("Student inserted successfully.");
	        } catch (SQLException e) {
	            System.out.println("Error inserting student.");
	        }
		   }
		   
		   void updateStudent()
		   {
			  try { 
			   query = "UPDATE students SET name = ?, age = ?, grade = ? WHERE id = ?";
			   sc = new Scanner(System.in);
			   System.out.print("Enter Student ID to update: ");
		        int id = sc.nextInt();
		        sc.nextLine();
		        System.out.print("Enter New Name: ");
		        String name = sc.next();
		        System.out.print("Enter New Age: ");
		        int age = sc.nextInt();
		        sc.nextLine();
		        System.out.print("Enter New Grade: ");
		        String grade = sc.next();
		        pstmt.setString(1, name);
	            pstmt.setInt(2, age);
	            pstmt.setString(3, grade);
	            pstmt.setInt(4, id);
	            int row = pstmt.executeUpdate();
	            if (row > 0)
	                System.out.println("Student updated successfully.");
	            else
	                System.out.println("No student found with that ID.");
	        } catch (SQLException e) {
	            System.out.println("Error updating student.");
	        }
			   
			   
			   
		   }
		  
		   void deleteStudent()
		  {
			   
			 try {  
			   query = "DELETE FROM students WHERE id = ?";
			   sc = new Scanner(System.in);
			   System.out.print("Enter Student ID to delete: ");
		        int id = sc.nextInt();
		        pstmt = con.prepareStatement(query);
		        pstmt.setInt(1, id);
	            int row = pstmt.executeUpdate();
	            if (row > 0)
	                System.out.println("Student deleted successfully.");
	            else
	                System.out.println("No student found with that ID.");
	        } catch (SQLException e) {
	            System.out.println("Error deleting student.");
	        }
		  }

}
