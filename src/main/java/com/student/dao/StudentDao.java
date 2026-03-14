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

	public void addStudents() {
		System.out.print("Enter the Number of Students You want to add: ");
		int n = sc.nextInt();
		System.out.println();
		try {

			Connection connection = DriverManager
					.getConnection(
							"jdbc:postgresql://localhost:5432/studentmanagementsystem", 
							"postgres", 
							"root"
					 );
			PreparedStatement preparedStatement = connection
					.prepareStatement(
							"INSERT INTO student VALUES(?,?,?,?)"
					 );

			while (n != 0) {
				System.out.print("Enter Student Id: ");
				int id = sc.nextInt();
				System.out.println();
				System.out.print("Enter Student Name: ");
				sc.nextLine();
				String name = sc.nextLine();
				System.out.println();
				System.out.print("Enter Student age: ");
				int age = sc.nextInt();
				System.out.println();
				System.out.print("Enter Student gender: ");
				sc.nextLine();
				String gender = sc.nextLine();
				System.out.println();

				preparedStatement.setInt(1, id);
				preparedStatement.setString(2, name);
				preparedStatement.setInt(3, age);
				preparedStatement.setString(4, gender);
				preparedStatement.addBatch();
				n--;
			}

			preparedStatement.executeBatch();
			connection.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void updateStudents() {
		System.out.print("Enter the Number of Students You want to update: ");
		int n = sc.nextInt();
		System.out.println();

		try {
			Connection connection = DriverManager
					.getConnection(
							"jdbc:postgresql://localhost:5432/studentmanagementsystem",
							"postgres",
							"root"
					 );

			// Update query: assumes 'id' is the primary key
			PreparedStatement preparedStatement = connection
					.prepareStatement(
							"UPDATE student SET name = ?, age = ?, gender = ? WHERE id = ?"
					 );

			while (n != 0) {
				System.out.print("Enter Student Id to update: ");
				int id = sc.nextInt();
				System.out.println();

				System.out.print("Enter New Student Name: ");
				sc.nextLine(); // consume leftover newline
				String name = sc.nextLine();
				System.out.println();

				System.out.print("Enter New Student Age: ");
				int age = sc.nextInt();
				System.out.println();

				System.out.print("Enter New Student Gender: ");
				sc.nextLine(); // consume leftover newline
				String gender = sc.nextLine();
				System.out.println();

				// Set parameters in order of query
				preparedStatement.setString(1, name);
				preparedStatement.setInt(2, age);
				preparedStatement.setString(3, gender);
				preparedStatement.setInt(4, id);

				preparedStatement.addBatch();
				n--;
			}

			preparedStatement.executeBatch();
			connection.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public void deleteStudents() {
		System.out.print("Enter the Number of Students You want to delete: ");
		int n = sc.nextInt();
		System.out.println();

		try {
		    Connection connection = DriverManager.getConnection(
		        "jdbc:postgresql://localhost:5432/studentmanagementsystem",
		        "postgres",
		        "root"
		    );

		    PreparedStatement preparedStatement = connection.prepareStatement(
		        "DELETE FROM student WHERE id = ?"
		    );

		    while (n != 0) {
		        System.out.print("Enter Student Id to delete: ");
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

	public void viewStudents() {
		try {
		    Connection connection = DriverManager.getConnection(
		        "jdbc:postgresql://localhost:5432/studentmanagementsystem",
		        "postgres",
		        "root"
		    );

		    Statement statement = connection.createStatement();
		    ResultSet resultSet = statement.executeQuery("SELECT * FROM student");

		    System.out.println("----- Student Records -----");
		    while (resultSet.next()) {
		        int id = resultSet.getInt("id");
		        String name = resultSet.getString("name");
		        int age = resultSet.getInt("age");
		        String gender = resultSet.getString("gender");

		        System.out.println("ID: " + id + 
		                           ", Name: " + name + 
		                           ", Age: " + age + 
		                           ", Gender: " + gender);
		    }

		    connection.close();

		} catch (SQLException e) {
		    e.printStackTrace();
		}

	}
}
