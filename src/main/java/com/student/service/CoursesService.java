package com.student.service;

import java.util.Scanner;

import com.student.dao.CoursesDao;

public class CoursesService {
	 Scanner sc = new Scanner(System.in);
	    CoursesDao coursesDao = new CoursesDao();

	    public void options() {
	        choices();
	        int key = sc.nextInt();
	        switch (key) {
	        case 1:
	            coursesDao.addCourse();
	            break;
	        case 2:
	            coursesDao.updateCourse();
	            break;
	        case 3:
	            coursesDao.deleteCourse();
	            break;
	        case 4:
	            coursesDao.viewCourses();
	            break;
	        case 5:
	            break;

	        default:
	            System.err.println("Enter Valid Choice");
	            break;
	        }
	    }

	    public void choices() {
	        System.out.println("1. Add Course");
	        System.out.println("2. Update Course");
	        System.out.println("3. Delete Course");
	        System.out.println("4. View Courses");
	        System.out.println("5. Return Main Menu");
	    }


}
