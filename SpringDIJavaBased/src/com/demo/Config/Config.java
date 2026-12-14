package com.demo.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.demo.Address;
import com.demo.User;


@Configuration
public class Config 
{		
	
	@Bean
    public User u() 
	{
        User uu = new User();
        uu.setUid(101);
        uu.setUname("Dinesh");
        uu.setUemail("dinesh@gmail.com");
        uu.setA1(a()); 
        return uu;
    }
	@Bean
	public Address a() 
	{
	    Address aa = new Address();
	    aa.setCity("kolgaon");
	    aa.setDist("Ahilyanagar");
	    return aa;
	}
	
	
	    
	    
}
