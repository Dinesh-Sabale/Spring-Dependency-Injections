package com.java;

public class Student 
{
	private String sname;
	private String scity;
	public Student(String sname, String scity) {
		super();
		this.sname = sname;
		this.scity = scity;
	}
	@Override
	public String toString() {
		return "Student [sname=" + sname + ", scity=" + scity + "]";
	}
	
}
