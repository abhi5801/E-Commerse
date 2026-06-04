package com.e_commerce.base;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication

public class ECommerceBackEndApplication {

	public static void main(String[] args) {
		
		SpringApplication.run(ECommerceBackEndApplication.class, args);
		
		System.out.println("This is backend _project");
	}

}
