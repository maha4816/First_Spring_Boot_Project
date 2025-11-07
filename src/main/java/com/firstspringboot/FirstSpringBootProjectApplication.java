package com.firstspringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
/* It is the combination of @ComponentScan,@EnableAutoConfiguration,
 * @SpringBootConfiguration annotation
 * it is used to run the spring boot application
 * it is used to sacn all the component classes
 * it is used to enable auto configuration*/
@SpringBootApplication
public class FirstSpringBootProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstSpringBootProjectApplication.class, args);
	}

}
