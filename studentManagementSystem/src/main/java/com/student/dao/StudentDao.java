package com.student.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class StudentDao {
	Scanner sc = new Scanner(System.in);
	private static String url = "jdbc:postgresql://localhost:5432/studentManagementSystem?user=postgres&password=root";
	
	// To register the student we have registerStudent()
	public void registerStudent() {
		
		String query = "INSERT INTO student VALUES(?,?,?,?);";
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(query);
			System.out.println("------------------------------------");
			System.out.print("Enter student ID: ");
			int id = sc.nextInt();
			System.out.print("Enter student name: ");
			String name = sc.next();
			System.out.print("Enter student email: ");
			String email = sc.next();
			System.out.print("Enter student Date of Birth: ");
			String dob = sc.next();
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, email);
			ps.setString(4, dob);
			ps.execute();
			System.out.println("------------------------------------");
			System.out.println("*** Record entered successfully! ***");
			connection.close();
			sc.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	// To Update student information we have updateStudent()
	public void updateStudent() {
		String query="UPDATE student SET student_name=? WHERE student_id=?";
		String query1="UPDATE student SET student_email=? WHERE student_id=?";
		String query2="UPDATE student SET student_dob=? WHERE student_id=?";
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection(url);
			System.out.print("Enter ID of the student that  you want to update: ");
			int id = sc.nextInt();
			System.out.println("PRESS 1 TO UPDATE NAME");
			System.out.println("PRESS 2 TO UPDATE EMAIL");
			System.out.println("PRESS 3 TO UPDATE DATE OF BIRTH");
			System.out.println("PRESS 4 TO RETURN TO PREVIOUS MENU");
			System.out.print("Enter Your Choice: ");
			int choice = sc.nextInt();
			switch(choice) {
			case 1:
				PreparedStatement ps = connection.prepareStatement(query);
				System.out.print("Enter new name: ");
				String name = sc.next();
				ps.setString(1, name);
				ps.setInt(2, id);
				ps.executeUpdate();
				System.out.println("Records Updated Successfully!!");
				break;
			case 2:
				PreparedStatement ps1 = connection.prepareStatement(query1);
				System.out.print("Enter new email: ");
				String email = sc.next();
				ps1.setString(1, email);
				ps1.setInt(2, id);
				ps1.executeUpdate();
				System.out.println("Records Updated Successfully!!");
				break;
			case 3:
				PreparedStatement ps2 = connection.prepareStatement(query2);
				System.out.print("Enter new date of birth: ");
				String dob = sc.next();
				ps2.setString(1, dob);
				ps2.setInt(2, id);
				ps2.executeUpdate();
				System.out.println("Records Updated Successfully!!");
				break;
			case 4:
				System.out.println("*** RETURNED BACK TO PREVIOUS MENU ***");
				return;
			}
			connection.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	// to enroll into a course we have enrollCourse()
	public void enrollCourse() {
		String query = "INSERT INTO enrollments VALUES(?,?,?,?)";
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(query);
			System.out.println();
			System.out.print("Enter Enrollment ID: ");
			int enrollID=sc.nextInt();
			System.out.print("Enter Student ID: ");
			int sID=sc.nextInt();
			System.out.print("Enter Course ID: ");
			int cID = sc.nextInt();
			System.out.print("Enter Your Grade: ");
			String grade = sc.next();
			ps.setInt(1, enrollID);
			ps.setInt(2, sID);
			ps.setInt(3, cID);
			ps.setString(4, grade);
			ps.execute();
			System.out.println();
			System.out.println("*** ENROLLED INTO COURSE SUCCESSFULLY! ***");
			connection.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	// to view all courses we have viewCourse()
	public void viewCourse() {
		String query = "SELECT * FROM course;";
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection(url);
			Statement statement = connection.createStatement();
			ResultSet executeQuery = statement.executeQuery(query);
			while(executeQuery.next()) {
				System.out.println("Course ID  |  Course Name  |  Credits");
				System.out.print(executeQuery.getInt(1)+"         ");
				System.out.print(executeQuery.getString(2)+"              ");
				System.out.print(executeQuery.getDouble(3)+" ");
				System.out.println();
			}
			connection.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	// to view the grade of a particular student we have viewGrade()
	public void viewGrade() {
		String query = "SELECT grade FROM enrollments WHERE student_id=?";
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(query);
			System.out.print("Enter Student ID: ");
			int id=sc.nextInt();
			ps.setInt(1, id);
			ResultSet r = ps.executeQuery();
			r.next();
			String grade = r.getString(1);
			System.out.println();
			System.out.println("Grade of student "+id+" is "+grade);
			connection.close();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
