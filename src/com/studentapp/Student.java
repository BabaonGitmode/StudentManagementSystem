package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentID;
	private List<String> courses;

	public Student(String name, int age, String studentID) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentID(studentID)) {
			this.name = name;
			this.age = age;
			this.studentID = studentID;
			courses = new ArrayList<String>();
		}
	}

	private boolean validateStudentID(String studentID) {
		String studentIDregex = "S-[0-9]+$";
		Pattern studentIdPattern = Pattern.compile(studentIDregex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentID);

		if (studentIdMatcher.matches()) {
			return true;
		}
		System.err.println("Invalid Student id !!!! please enter valid Student id like S-12");
		return false;
	}

	public void enrollCourse(String course) {
		if (validateCoursename(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println("Student is enrolled to " + course + "  Successfully");

			} else {
				System.out.println("Student already enrolled to the course" + course);
			}
		}
	}

	public void printStudentInformation() {
		System.out.println("======= Student Information =========");
		System.out.println("Student name :" + name);
		System.out.println("Student Age :" + age);
		System.out.println("Student ID :" + studentID);
		System.out.println("Enrolled for :" + courses);  
	}

	public boolean validateAge(int age) {
		if (age >= 19 && age <= 35) {
			return true;
		} else {
			System.err.println("Invalid age!!! Student age needs to be between 19 and 35  :" + age);
			return false;
		}
	}

	public boolean validateName(String name) {

		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);

		if (nameMatcher.matches()) {
			return true;
		} else {
			System.out.println("Invalid name!!! Please enter alphbets only ");
		}
		return false;

	}

	public boolean validateCoursename(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("Devops")) {
			return true;
		} else {
			System.out
					.println("Invalid course name!!! Please select valid course name from the List [Java,DSA,Devops ");
			return false;
		}
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentID=" + studentID + ", courses=" + courses + "]";
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentID() {
		return studentID;
	}

	public List<String> getCourses() {
		return courses;
	}

}
