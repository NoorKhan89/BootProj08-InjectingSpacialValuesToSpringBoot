package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.sbeans.Employee;

@SpringBootApplication
public class BootProj08InjectingSpacialValuesToSpringBootApplication {

	public static void main(String[] args) {
		// Get IOC Containers
	ApplicationContext ctx = SpringApplication.run(BootProj08InjectingSpacialValuesToSpringBootApplication.class, args);
	
	// get Spring Bean class object 
	Employee emp = ctx.getBean("emp",Employee.class);
	System.out.println("Emp -->"+emp);
	
	// close the container
	((ConfigurableApplicationContext) ctx).close();
	
	}

}
