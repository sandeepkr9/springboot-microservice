package com.example.employeeservice;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class EmployeeServiceApplication {

	@Bean
	public ModelMapper modelMapper(){
		return new ModelMapper();
	}

	//creating the bean of rest-template for microservice communication
//	@Bean
//	public RestTemplate restTemplate(){
//		return new RestTemplate();
//	}

	//creating bean for web-client for microservice communication
//	@Bean
//	public WebClient webClient(){
//		return WebClient.builder().build();
//	}

	public static void main (String[] args) {
		SpringApplication.run(EmployeeServiceApplication.class, args);
	}

}
