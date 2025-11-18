package com.tns.dependencyInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MathsExam {

	public static void main(String[] args) {
		
		ApplicationContext con=new ClassPathXmlApplicationContext("beans.xml");
		
		//setter injection
		Student virat=con.getBean("virat",Student.class);
		Student rohit=con.getBean("rohit",Student.class);
		
		virat.showInfo();
		rohit.showInfo();
		
		//Constructor injection
		Student1 dh=con.getBean("dhoni",Student1.class);
		Student1 sa=con.getBean("sachin",Student1.class);
		
		dh.showInfo();
		sa.showInfo();
		
	}
}