package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main2 {
	private static ArrayList<Student> studentList;

	public static void main(String[] args) {
		// System.out.println("******** Student Management System *************");
		// System.out.println("********** Welcome **************");
		studentList=new ArrayList<Student>();
		Student s1;
		s1 = new Student("Kajal", 22, "S-123");// object
		// s1.printStudentInformation();
		 s1.enrollCourse("Java");
		// s1.enrollCourse("DSA");
		// s1.enrollCourse("Devops");
		// s1.enrollCourse("C#");
		// s1.printStudentInformation();

		Student s2 = new Student("Taj shaik", 21, "S-234");
		s2.enrollCourse("Java");

		// System.out.println(s1);

		Student s3 = new Student("Gousia", 25, "S-235");
		s3.enrollCourse("Devops");
		
		Student s4 = new Student("Mohid", 26, "S-236");
		s3.enrollCourse("Devops");

		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);
		

		Student result = findStudentByID("S-235");
		System.out.println("Result " + result);
		sortByName();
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
