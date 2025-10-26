package com.carrito.carrito_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.carrito.carrito_api")
public class CarritoApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(CarritoApiApplication.class, args);
	}

}
