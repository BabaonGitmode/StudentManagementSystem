package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main4 {
	private static ArrayList<Student> studentList;
	private static Scanner scanner;

	public static void main(String[] args) {
		// System.out.println("******** Student Management System *************");
		// System.out.println("********** Welcome **************");
		studentList = new ArrayList<Student>();
		scanner = new Scanner(System.in);
		while (true) {

			System.out.println("1. Register a Student");
			System.out.println("2. Find a student with the student id");
			System.out.println("3. List all student information");
			System.out.println("4. List student information in Sorted Order");
			System.out.println("5. Exit");

			int option = scanner.nextInt();

			switch (option) {

			case 1:
				enrollStudent(scanner);
				break;

			case 2:
				findStudentByID(scanner);
				break;
			case 3:
				printAllstudentData();
				break;

			case 4:
				sortByName();
				break;

			case 5:
				exit();
				break;

			default:
				System.out.println("Invalid option selected !.........Enter between 1 to 5");

			}
		}
	}

	private static void printAllstudentData() {
		if(studentList.size()>0) {
			
		
		System.out.println("--------------Print all Student data--------------");
		for (Student student : studentList) {
			student.printStudentInformation();
			
		}
		System.out.println("---------------*****************************--------------------");
		}
		else {
			System.err.println("Student list is empty!!! no student record found");
		}

	}

	private static void exit() {
		System.out.println("Good Bye!!");
		System.exit(0);

	}

	private static void findStudentByID(Scanner scanner2) {
		Student studentFound = null;
		System.out.println("Enter the student Id");
		String studentID= scanner2.next();
		try {

			studentFound = studentList.stream().filter(student -> student.getStudentID().equalsIgnoreCase(studentID)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Data found"));
		} catch (RuntimeException e) {
			System.err.println("Student with the ID" + studentID + "not found");
		}

		studentFound.printStudentInformation();

	}

	private static void enrollStudent(Scanner scanner2) {
		System.out.println("Enter Student name : ");
		String studentname = scanner2.next();
		System.out.println("Student name added");

		System.out.println("Enter Student age : ");
		int studentage = scanner2.nextInt();
		System.out.println("Student age added");

		System.out.println("Enter Student Id : ");
		String studentId = scanner2.next();
		System.out.println("Student Id added");

		Student newstudent = new Student(studentname, studentage, studentId);
		studentList.add(newstudent);

		while (true) {
			System.out.println("Enter the course to be enrolled......Type Done to exit");
			String courseName = scanner2.next();

			if (courseName.equalsIgnoreCase("done")) {
				break;
			}

			newstudent.enrollCourse(courseName);
		}

		newstudent.printStudentInformation();

	}

	private static void sortByName() {
		Comparator<Student> studentNameComparator = new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}

		};
		Collections.sort(studentList, studentNameComparator);
		printAllstudentData();
		//System.out.println(studentList);
	}

	public static Student findStudentByID(String studentID) {
		Student result = null;
		try {

			result = studentList.stream().filter(x -> x.getStudentID().equalsIgnoreCase(studentID)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Data found"));
		} catch (RuntimeException e) {
			System.err.println("Student with the ID" + studentID + "not found");
		}

		return result;

	}

}
