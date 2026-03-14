package com.student.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class CoursesDao {
	Scanner sc = new Scanner(System.in);

    // Add Course
    public void addCourse() {
        System.out.print("Enter the Number of Courses You want to add: ");
        int n = sc.nextInt();
        System.out.println();

        try {
            Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/studentmanagementsystem",
                "postgres",
                "root"
            );

            PreparedStatement preparedStatement = connection.prepareStatement(
                "INSERT INTO courses VALUES(?,?,?)"
            );

            while (n != 0) {
                System.out.print("Enter Course Id: ");
                int id = sc.nextInt();
                System.out.println();

                System.out.print("Enter Course Name: ");
                sc.nextLine(); // consume newline
                String cname = sc.nextLine();
                System.out.println();

                System.out.print("Enter Course Fees: ");
                double fees = sc.nextDouble();
                System.out.println();

                preparedStatement.setInt(1, id);
                preparedStatement.setString(2, cname);
                preparedStatement.setDouble(3, fees);

                preparedStatement.addBatch();
                n--;
            }

            preparedStatement.executeBatch();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Course
    public void updateCourse() {
        System.out.print("Enter the Number of Courses You want to update: ");
        int n = sc.nextInt();
        System.out.println();

        try {
            Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/studentmanagementsystem",
                "postgres",
                "root"
            );

            PreparedStatement preparedStatement = connection.prepareStatement(
                "UPDATE courses SET cname = ?, fees = ? WHERE id = ?"
            );

            while (n != 0) {
                System.out.print("Enter Course Id to update: ");
                int id = sc.nextInt();
                System.out.println();

                System.out.print("Enter New Course Name: ");
                sc.nextLine();
                String cname = sc.nextLine();
                System.out.println();

                System.out.print("Enter New Course Fees: ");
                double fees = sc.nextDouble();
                System.out.println();

                preparedStatement.setString(1, cname);
                preparedStatement.setDouble(2, fees);
                preparedStatement.setInt(3, id);

                preparedStatement.addBatch();
                n--;
            }

            preparedStatement.executeBatch();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Course
    public void deleteCourse() {
        System.out.print("Enter the Number of Courses You want to delete: ");
        int n = sc.nextInt();
        System.out.println();

        try {
            Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/studentmanagementsystem",
                "postgres",
                "root"
            );

            PreparedStatement preparedStatement = connection.prepareStatement(
                "DELETE FROM courses WHERE id = ?"
            );

            while (n != 0) {
                System.out.print("Enter Course Id to delete: ");
                int id = sc.nextInt();
                System.out.println();

                preparedStatement.setInt(1, id);
                preparedStatement.addBatch();
                n--;
            }

            preparedStatement.executeBatch();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View Courses
    public void viewCourses() {
        try {
            Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/studentmanagementsystem",
                "postgres",
                "root"
            );

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM courses");

            System.out.println("----- Course Records -----");
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String cname = resultSet.getString("cname");
                double fees = resultSet.getDouble("fees");

                System.out.println("ID: " + id +
                                   ", Name: " + cname +
                                   ", Fees: " + fees);
            }

            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}
