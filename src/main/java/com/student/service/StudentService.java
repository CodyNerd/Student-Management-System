package com.student.service;

import java.util.Scanner;

import com.student.dao.StudentDao;

public class StudentService {
	Scanner sc = new Scanner(System.in);
	StudentDao studentDao = new StudentDao();
	
	public void options() {
		choices();
		int key = sc.nextInt();
		switch (key) {
		case 1:
			studentDao.addStudents();
			break;
		case 2:
			studentDao.updateStudents();
			break;
		case 3:
			studentDao.deleteStudents();
			break;
		case 4:
			studentDao.viewStudents();
			break;
		case 5:
			break;

		default:
			System.err.println("Enter Valid Choice");
			break;
		}
	}
	
	public void choices() {
		System.out.println("1. Add Student");
		System.out.println("2. Update Student");
		System.out.println("3. Delete Student");
		System.out.println("4. View Students");
		System.out.println("5. Return Main Menu");
	}
	
}
