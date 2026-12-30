package com.cts;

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
•@EnableAutoConfiguration: Turns on Spring Boot's auto-configuration, setting up things like embedded servers or data sources based on what's on your classpath.
*/
@SpringBootApplication
public class SpringrestCrudApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringrestCrudApplication.class, args);
		System.out.println("Hello spring");
	}

}
