package com.cts.springrest_crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
@SpringBootConfiguration
•Indicates that the class provides Spring configuration.
•It is a specialized form of @Configuration. @SpringBootConfiguration
•Indicates that the class provides Spring configuration.
•It is a specialized form of @Configuration.@ComponentScan
•Searches for Spring-managed components.
•Detects @Component, @Service, @Repository and @Controller.
*/
@SpringBootApplication
public class SpringrestCrudApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringrestCrudApplication.class, args);
	}

}
