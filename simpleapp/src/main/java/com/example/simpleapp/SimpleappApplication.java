package com.example.simpleapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SimpleappApplication {

	public static void main(String[] args) {

		ApplicationContext content = SpringApplication.run(SimpleappApplication.class, args);
		Alien a1 = content.getBean(Alien.class);
		a1.build();
	}

}

//		since this is sprig it will create a object IOC container
//		to get the object from IOC container
//		ioc container is Application Context
//		spring does not create a object of all class by default since it makes burden for jvm
//		to took to spring we can use config or annotation

