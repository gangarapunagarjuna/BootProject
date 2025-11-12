package com.dell;

import java.io.PrintStream;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.dell.sbeans.Employee;

@SpringBootApplication
public class BootProj1FileApplication {

	public static void main(String[] args) {
		
		System.out.println("Start the application");
	
	ApplicationContext ctx= SpringApplication.run(BootProj1FileApplication.class, args);
	
	System.out.println("EMployee is object is");
	
	Employee emp= ctx.getBean("emp",Employee.class);
	System.out.println(emp);
	
	  ((ConfigurableApplicationContext) ctx).close();
	
	}

}
