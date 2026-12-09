package com.office.constructor;

public class Student {

	String name;
	int grade;
	int age;
	String major;
	
	// 생성자
	
	// 생성하지 않을 경우 디폴드 생성자 사용
//	public Student() {
//		System.out.println("constructor: ");
//		
//		
//	}
	
	
	// 오버로딩시, 등록해둔 여러 방식중 하나를 이용해서 객체 생성 가능.
	
	// 생성자 오버로딩(overloading, 과적)
	
	// 매개변수: 객체를 생성하는 쪽과 생성하려는 쪽의 관계를 맺어준다.
	// 오버로딩 시 매개변수의 타입과 갯수가 달라야한다.
	
	public Student() {
		
	}
	
	public Student(String name) {
		
		this.name = name;
		
	}
	
	public Student(String name, int grade) {
		this.name = name;
		this.grade = grade;
	}
	
	public Student(String name, int grade, int age, String major) {
		
		this.name = name;
		this.grade = grade;
		this.age = age;
		this.major = major;
		
	}
	
	
	public int printInfo() {
		System.out.println("Name :" + name);
		System.out.println("Grade :" + grade);
		System.out.println("Age :" + age);
		System.out.println("Major :" + major);
		
		// 데이터를 호출부로 반환할경우
		return 10;
	}
	
}
