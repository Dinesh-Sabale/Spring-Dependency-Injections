package com.java.MainClass;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.java.Teacher;

public class Test 
{

	public static void main(String[] args) 
	{
		ApplicationContext aa=new ClassPathXmlApplicationContext("/com/java/Config/Config.xml");
		Teacher tt=(Teacher) aa.getBean("a1");
		tt.show();
	}

}
