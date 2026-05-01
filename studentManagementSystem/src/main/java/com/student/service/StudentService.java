package com.student.service;

import java.util.Scanner;

import com.student.dao.StudentDao;

public class StudentService {
	Scanner sc = new Scanner(System.in);
	public  void showMenu() {
		StudentDao sd = new StudentDao();
		System.out.println();
		System.out.println("------ STUDENT MENU ------");
		System.out.println("PRESS 1 TO REGISTER");
		System.out.println("PRESS 2 TO UPDATE YOUR PROFILE");
		System.out.println("PRESS 3 TO ENROLL IN A COURSE");
		System.out.println("PRESS 4 TO VIEW ALL COURSES");
		System.out.println("PRESS 5 TO VIEW GRADE");
		System.out.println("PRESS 6 TO RETURN TO PREVIOUS MENU");
		System.out.print("Enter Your Choice: ");
		int choice = sc.nextInt();
		switch(choice) {
		case 1:
			sd.registerStudent();
			break;
		case 2:
			sd.updateStudent();
			break;
		case 3:
			sd.enrollCourse();
			break;
		case 4:
			sd.viewCourse();
			break;
		case 5:
			sd.viewGrade();
			break;
		case 6:
			return;
		}
	}
}
