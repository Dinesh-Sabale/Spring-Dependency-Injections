package com.demo;

import org.springframework.beans.factory.annotation.Autowired;

public class User 
{
	private int uid;
	private String uname;
	private String uemail;
	@Autowired
	private Address a1;
	
	public int getUid() {
		return uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
	}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getUemail() {
		return uemail;
	}

	public void setUemail(String uemail) {
		this.uemail = uemail;
	}

	public Address getA1() {
		return a1;
	}

	public void setA1(Address a1) {
		this.a1 = a1;
	}

	public void show()
	{
		System.out.println("User id is "+uid);
		System.out.println("Username is "+uname);
		System.out.println("Useremail is "+uemail);
		System.out.println("City is "+a1.getCity());
		System.out.println("Dist is "+a1.getDist());
	}
}
