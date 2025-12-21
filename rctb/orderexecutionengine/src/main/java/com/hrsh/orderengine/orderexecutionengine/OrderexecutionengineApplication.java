package com.hrsh.orderengine.orderexecutionengine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@EnableRetry
public class OrderexecutionengineApplication {
	public static void main(String[] args) {
		SpringApplication.run(OrderexecutionengineApplication.class, args);
	}
}
