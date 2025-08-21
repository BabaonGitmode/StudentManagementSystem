package com.studentapp;

public class Main {

	public static void main(String[] args) {
		System.out.println("******** Student Management System *************");
		System.out.println("********** Welcome **************");
		
		Student s1;
		s1=new Student("kajal shaik", 22, "S-123");//object
		//s1.printStudentInformation();
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("Devops");
		s1.enrollCourse("C#");
		s1.printStudentInformation();
		
		Student s2= new Student("Taj shaik", 21, "S-234");
		s2.enrollCourse("Java");
		s2.printStudentInformation();
		//System.out.println(s1);
		
		Student s3= new Student("Gousia", 25, "S-235");
		s2.enrollCourse("Devops");
		s2.printStudentInformation();

	}

}
