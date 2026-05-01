package com.student.main;

import java.util.Scanner;

import com.student.service.AdminService;
import com.student.service.StudentService;

public class StudentDriver {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("****** WELCOME TO STUDENT MANAGEMENT SYSTEM ******");
		System.out.println();
		System.out.println("PRESS 1 TO OPEN STUDENT SERVICE");
		System.out.println("PRESS 2 TO OPEN ADMIN SERVICE");
		System.out.println("PRESS 3 TO OPEN SYSTEM FEATURES");
		System.out.println("PRESS 4 TO EXIT");
		System.out.print("Enter Your Choice: ");
		int choice = sc.nextInt();
		switch(choice) {
		case 1:
			StudentService stuService = new StudentService();
			stuService.showMenu();
			break;
		case 2:
			AdminService adService = new AdminService();
			adService.showMenu();
			break;
		case 3:
			System.out.println("Opening system features");
			break;
		case 4:
			System.out.println("Exiting...");
			return;
		default:
			System.out.println("Invalid Choice!!!");
		}
	}
}
