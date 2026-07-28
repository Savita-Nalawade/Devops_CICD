package Devops.Devops_CICD;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DevopsCicdApplication {

	public static void main(String[] args) {
		SpringApplication.run(DevopsCicdApplication.class, args);

		System.out.println("=================================");
		System.out.println("Spring Boot Application Started");
		System.out.println("CI/CD Pipeline Executed Successfully");
		System.out.println("Welcome to ABC Bank Application");
		System.out.println("=================================");
	}

}

