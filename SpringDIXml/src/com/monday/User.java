package com.monday;

public class User
{
	private int uid;
	private String uname;
	private String ucity;
	private Product p;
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
	public String getUcity() {
		return ucity;
	}
	public void setUcity(String ucity) {
		this.ucity = ucity;
	}
	public Product getP() {
		return p;
	}
	public void setP(Product p) {
		this.p = p;
	}

	public void show()
	{
		System.out.println("User id is "+uid);
		System.out.println("Username is "+uname);
		System.out.println("User city is "+ucity);
		System.out.println("Product Id is "+p.getPid());
		System.out.println("Product name  is "+p.getPname());
	}
}
