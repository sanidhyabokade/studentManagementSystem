package com.student.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class AdminDao {
	private static String url = "jdbc:postgresql://localhost:5432/studentManagementSystem?user=postgres&password=root";
	Scanner sc = new Scanner(System.in);
	public void crudOp() {
		System.out.println();
		System.out.println("PRESS 1 TO ADD A COURSE");
		System.out.println("PRESS 2 TO UPDATE A COURSE");
		System.out.println("PRESS 3 TO DELETE A COURSE");
		System.out.print("Enter your choice: ");
		int choice = sc.nextInt();
		switch(choice) {
		case 1:
			addCourse();
			break;
		case 2:
			updateCourse();
			break;
		case 3:
			deleteCourse();
			break;
		}
	}
	
	public static void addCourse() {
		String query = "INSERT INTO course VALUES(?,?,?)";
		Scanner sc = new Scanner(System.in);
		try {
			Class.forName("org.postgresql.Driver");
			Connection c = DriverManager.getConnection(url);
			PreparedStatement ps = c.prepareStatement(query);
			System.out.println();
			System.out.print("Enter Course ID: ");
			int cID= sc.nextInt();
			System.out.print("Enter Course Name: ");
			String cName = sc.next();
			System.out.print("Enter Course Credits: ");
			double credits = sc.nextDouble();
			ps.setInt(1, cID);
			ps.setString(2,cName);
			ps.setDouble(3, credits);
			ps.execute();
			System.out.println();
			System.out.println("*** COURSE ADDED SUCCESSFULLY ***");
			c.close();
			sc.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void deleteCourse() {
		String query = "DELETE FROM course WHERE course_id=?";
		Scanner sc = new Scanner(System.in);
		try {
			Class.forName("org.postgresql.Driver");
			Connection c = DriverManager.getConnection(url);
			PreparedStatement ps = c.prepareStatement(query);
			System.out.println();
			System.out.print("Enter Course ID of the Course you want to delete: ");
			int cID= sc.nextInt();
			ps.setInt(1, cID);
			ps.executeUpdate();
			System.out.println();
			System.out.println("*** Course "+cID+" Deleted Successfully ***");
			c.close();
			sc.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void updateCourse() {
		String query = "UPDATE course SET course_name=? WHERE course_id=?";
		String query1 = "UPDATE course SET credits=? WHERE course_id=?";
		Scanner sc = new Scanner(System.in);
		try {
			Class.forName("org.postgresql.Driver");
			Connection c = DriverManager.getConnection(url);
			System.out.println();
			System.out.print("Enter Course ID of the Course you want to Update: ");
			int cID= sc.nextInt();
			System.out.println();
			System.out.println("PRESS 1 TO UPDATE COURSE NAME");
			System.out.println("PRESS 2 TO UPDATE CREDITS");
			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();
			switch(choice) {
			case 1:
				PreparedStatement ps = c.prepareStatement(query);
				ps.setInt(2, cID);
				System.out.print("Enter new Course Name: ");
				String cName = sc.next();
				ps.setString(1, cName);
				ps.executeUpdate();
				System.out.println("*** Course Name Updated to "+cName+" ***");
				c.close();
				sc.close();
				break;
			case 2:
				PreparedStatement ps1 = c.prepareStatement(query1);
				ps1.setInt(2, cID);
				System.out.print("Enter new Credits: ");
				double credits = sc.nextDouble();
				ps1.setDouble(1, credits);
				ps1.executeUpdate();
				System.out.println();
				System.out.println("*** Credits Updated to "+credits+" ***");
				c.close();
				sc.close();
				break;
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	
	// To view all student we have viewStudent()
	public void viewStudent() {
		String query = "SELECT * FROM student;";
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection(url);
			Statement st = connection.createStatement();
			ResultSet rs = st.executeQuery(query);
			System.out.println("Student ID | Student Name |       Email       | Date of Birth");
			while(rs.next()) {
				System.out.print(rs.getInt(1)+"          ");
				System.out.print(rs.getString(2)+"          ");
				System.out.print(rs.getString(3)+"      ");
				System.out.print(rs.getString(4)+" ");
				System.out.println();
			}
			connection.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	// To view all courses we have viewCourse()
	public void viewCourse() {
		String query = "SELECT * FROM course;";
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection(url);
			Statement st = connection.createStatement();
			ResultSet rs = st.executeQuery(query);
			System.out.println("Course ID | Course Name | Credits   ");
			while(rs.next()) {
				System.out.print(rs.getInt(1)+"       ");
				System.out.print(rs.getString(2)+"        ");
				System.out.print(rs.getDouble(3)+"       ");
				System.out.println();
			}
			connection.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	// To view all enrollments we have viewEnrollment()
	public void viewEnrollment() {
		String query = "SELECT * FROM enrollments;";
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection(url);
			Statement st = connection.createStatement();
			ResultSet rs = st.executeQuery(query);
			System.out.println("Enrollment ID | Student ID | Course ID | Grade");
			while(rs.next()) {
				System.out.print(rs.getInt(1)+"          ");
				System.out.print(rs.getInt(2)+"          ");
				System.out.print(rs.getInt(3)+"      ");
				System.out.print(rs.getString(4)+" ");
				System.out.println();
			}
			connection.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	// To assign grades using function we have assignGrade() and functions in plpgsql
	public void assignGrade() {
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection =  DriverManager.getConnection(url);
			CallableStatement cs = connection.prepareCall("SELECT assign_grade(?,?)");
			System.out.print("Enter Enrollment ID to Assign Grade: ");
			int enroll_id = sc.nextInt();
			System.out.print("Assign Grade: ");
			String grade = sc.next();
			cs.setString(1, grade);
			cs.setInt(2, enroll_id);
			ResultSet executeQuery = cs.executeQuery();
			executeQuery.next();
			System.out.println();
			System.out.println("Grade Assigned Successfully!!");
			connection.close();
			sc.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	// To add all records at once in all the three tables we have allDetails()
	public void allDetails() {
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection(url);
			CallableStatement cs = connection.prepareCall("Call add_details(?,?,?,?,?,?,?,?,?);");
			
			while(true) {
				System.out.println();
				System.out.print("Enter Course ID: ");
				int c_id = sc.nextInt();
				System.out.print("Enter Course Name: ");
				String c_name = sc.next();
				System.out.print("Enter Credits: ");
				double credits = sc.nextDouble();
				System.out.print("Enter Student ID: ");
				int s_id = sc.nextInt();
				System.out.print("Enter Student Name: ");
				String s_name = sc.next();
				System.out.print("Enter Student Email: ");
				String email = sc.next();
				System.out.print("Enter Date of Birth: ");
				String dob = sc.next();
				System.out.print("Enter Enrollment ID: ");
				int enroll_id = sc.nextInt();
				System.out.print("Enter Grade: ");
				String grade = sc.next();
				cs.setInt(1, c_id);
				cs.setString(2, c_name);
				cs.setDouble(3, credits);
				cs.setInt(4, s_id);
				cs.setString(5, s_name);
				cs.setString(6, email);
				cs.setString(7, dob);
				cs.setInt(8, enroll_id);
				cs.setString(9, grade);
				cs.addBatch();
				cs.execute();
				System.out.print("Add More Records? (y/n): ");
				String choice = sc.next();
				if(choice.equalsIgnoreCase("n")) {
					break;
				}
			}
			connection.close();
			sc.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
