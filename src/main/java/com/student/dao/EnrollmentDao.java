package com.student.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EnrollmentDao {
	Scanner sc = new Scanner(System.in);

    // Add Enrollment
    public void addEnrollment() {
        System.out.print("Enter the Number of Enrollments You want to add: ");
        int n = sc.nextInt();
        System.out.println();

        try (Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/studentmanagementsystem",
                "postgres", "root")) {

            PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO enrollments VALUES(?,?,?)"
            );

            while (n != 0) {
                System.out.print("Enter Enrollment Id: ");
                int id = sc.nextInt();

                System.out.print("Enter Grade: ");
                sc.nextLine(); // consume newline
                String grade = sc.nextLine();

                System.out.print("Enter Credits: ");
                int credits = sc.nextInt();

                ps.setInt(1, id);
                ps.setString(2, grade);
                ps.setInt(3, credits);

                ps.addBatch();
                n--;
            }

            ps.executeBatch();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Enrollment
    public void updateEnrollment() {
        System.out.print("Enter the Number of Enrollments You want to update: ");
        int n = sc.nextInt();

        try (Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/studentmanagementsystem",
                "postgres", "root")) {

            PreparedStatement ps = connection.prepareStatement(
                "UPDATE enrollments SET grade = ?, credits = ? WHERE id = ?"
            );

            while (n != 0) {
                System.out.print("Enter Enrollment Id to update: ");
                int id = sc.nextInt();

                System.out.print("Enter New Grade: ");
                sc.nextLine();
                String grade = sc.nextLine();

                System.out.print("Enter New Credits: ");
                int credits = sc.nextInt();

                ps.setString(1, grade);
                ps.setInt(2, credits);
                ps.setInt(3, id);

                ps.addBatch();
                n--;
            }

            ps.executeBatch();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Enrollment
    public void deleteEnrollment() {
        System.out.print("Enter the Number of Enrollments You want to delete: ");
        int n = sc.nextInt();

        try (Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/studentmanagementsystem",
                "postgres", "root")) {

            PreparedStatement ps = connection.prepareStatement(
                "DELETE FROM enrollments WHERE id = ?"
            );

            while (n != 0) {
                System.out.print("Enter Enrollment Id to delete: ");
                int id = sc.nextInt();

                ps.setInt(1, id);
                ps.addBatch();
                n--;
            }

            ps.executeBatch();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View Enrollments
    public void viewEnrollments() {
        try (Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/studentmanagementsystem",
                "postgres", "root")) {

            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM enrollments");

            System.out.println("----- Enrollment Records -----");
            while (rs.next()) {
                int id = rs.getInt("id");
                String grade = rs.getString("grade");
                int credits = rs.getInt("credits");

                System.out.println("Enrollment ID: " + id +
                                   ", Grade: " + grade +
                                   ", Credits: " + credits);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



}
