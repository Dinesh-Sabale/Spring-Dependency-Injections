package com.monday.MainClass;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.monday.User;

public class Test 
{
	public static void main(String[] args) 
	{
		ApplicationContext aa=new ClassPathXmlApplicationContext("/com/monday/Config/Config.xml");
		User u=(User)aa.getBean("a1");
		u.show();
	}
}
