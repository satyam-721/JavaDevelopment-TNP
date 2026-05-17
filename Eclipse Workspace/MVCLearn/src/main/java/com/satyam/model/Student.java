package com.satyam.model;

public class Student {
	
	public Student() {
		System.out.println("Student Constructor Called");
		
	}
	
	private int roll;
	private String name;
	private int marks;
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	
	
}
