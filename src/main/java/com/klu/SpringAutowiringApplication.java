package com.klu;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SpringAutowiringApplication {

	public static void main(String[] args) {
		
		// Load Spring Context from XML
		ApplicationContext context = 
			new ClassPathXmlApplicationContext("applicationContext.xml");
		
		// Get Student bean
		Student student = context.getBean(Student.class);
		
		// Display student details
		student.display();
		
		// Close context
		((ClassPathXmlApplicationContext) context).close();
	}

}
