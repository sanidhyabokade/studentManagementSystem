package com.student.service;

import java.util.Scanner;

import com.student.dao.AdminDao;

public class AdminService {
	Scanner sc = new Scanner(System.in);
	AdminDao ad = new AdminDao();
	public void showMenu() {
		System.out.println();
		System.out.println("-------- ADMIN MENU --------");
		System.out.println("PRESS 1 TO ADD/UPDATE/DELETE ANY COURSE");
		System.out.println("PRESS 2 TO VIEW ALL STUDENT");
		System.out.println("PRESS 3 TO VIEW ALL COURSE");
		System.out.println("PRESS 4 TO VIEW ALL ENROLLMENTS");
		System.out.println("PRESS 5 ASSIGN GRADES(using functions)");
		System.out.println("PRESS 6 ADD COURSE,STUDENT,ENROLLMENTS (using Stored Procedure)");
		System.out.println("PRESS 7 TO RETURN TO PREVIOUS MENU");
		System.out.print("Enter your choice: ");
		int choice = sc.nextInt();
		switch(choice) {
		case 1:
			ad.crudOp();
			break;
		case 2:
			ad.viewStudent();
			break;
		case 3:
			ad.viewCourse();
			break;
		case 4:
			ad.viewEnrollment();
			break;
		case 5:
			ad.assignGrade();
			break;
		case 6:
			ad.allDetails();
			break;
		case 7:
			return;
		}
	}
}
