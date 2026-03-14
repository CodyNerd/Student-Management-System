package com.student.service;

import java.util.Scanner;

import com.student.dao.EnrollmentDao;

public class EnrollmentService {
	Scanner sc = new Scanner(System.in);
    EnrollmentDao enrollmentDao = new EnrollmentDao();

    public void options() {
        choices();
        int key = sc.nextInt();
        switch (key) {
        case 1:
            enrollmentDao.addEnrollment();
            break;
        case 2:
            enrollmentDao.updateEnrollment();
            break;
        case 3:
            enrollmentDao.deleteEnrollment();
            break;
        case 4:
            enrollmentDao.viewEnrollments();
            break;
        case 5:
            break;

        default:
            System.err.println("Enter Valid Choice");
            break;
        }
    }

    public void choices() {
        System.out.println("1. Add Enrollment");
        System.out.println("2. Update Enrollment");
        System.out.println("3. Delete Enrollment");
        System.out.println("4. View Enrollments");
        System.out.println("5. Return Main Menu");
    }


}
