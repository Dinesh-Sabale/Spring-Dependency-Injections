package com.java;

public class Teacher 
{
	private int tid;
	private String tname;
	private String tbatch;
	private Student ss;
	public Teacher(int tid, String tname, String tbatch, Student ss) {
		super();
		this.tid = tid;
		this.tname = tname;
		this.tbatch = tbatch;
		this.ss = ss;
	}
	
	public void show()
	{
		System.out.println("Teacher id is "+tid);
		System.out.println("Teacher name is "+tname);
		System.out.println("Teacher batch is "+tbatch);
		System.out.println("Studenrt details are "+ss);
	}
}
