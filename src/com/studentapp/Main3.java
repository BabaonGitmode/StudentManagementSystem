package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main3 {
	private static ArrayList<Student> studentList;

	public static void main(String[] args) {
		 System.out.println("******** Student Management System *************");
		System.out.println("********** Welcome **************");
		studentList=new ArrayList<Student>();
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter student name :" );
		String name=scanner.next();
		System.out.println("You have entered the name : "+ name);
		
		System.out.println("Enter student age :" );
		int age=scanner.nextInt();
		System.out.println("You have entered the age : "+ age);
		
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
		System.out.println(studentList);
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
