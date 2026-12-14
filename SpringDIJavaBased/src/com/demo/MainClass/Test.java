package com.demo.MainClass;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.demo.User;
import com.demo.Config.Config;

public class Test

{

	public static void main(String[] args) 
	{
		ApplicationContext a1= new AnnotationConfigApplicationContext(Config.class);
		User u1= a1.getBean(User.class);
		u1.show();
	}

}
