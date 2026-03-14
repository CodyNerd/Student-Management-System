package com.student.main;


import java.util.Scanner;

import com.student.service.CoursesService;
import com.student.service.EnrollmentService;
import com.student.service.StudentService;

public class StudentDriver {
	
	public static void main(String[] args) {
		StudentService studentService = new StudentService();
		CoursesService coursesService = new CoursesService();
		EnrollmentService enrollmentService = new EnrollmentService();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("WELCOME TO STUDENT MANAGEMENT SYSTEM");
		
		boolean check = true;
		while(check) {
			choice();
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				studentService.options();
				break;
			case 2:
				coursesService.options();
				break;
			case 3:
				enrollmentService.options();
				break;
			case 4:
				check = false;
				break;
			default:
				System.err.println("Enter Valid Choice");
				break;
			}
		}
	}
	
	public static void choice() {
		System.out.println("Enter Your Choice");
		System.out.println("1. Student Menu");
		System.out.println("2. Course Menu");
		System.out.println("3. Enrollment Menu");
		System.out.println("4. Exit");
	}
}
