package com.garage.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.garage.backend.model.Car;
import com.garage.backend.model.Vehicle;

// import com.garage.backend.components.WelcomeMessages;

@SpringBootApplication
public class GarageManagementBackendApplication {

	public static void main(String[] args) {
		var app = SpringApplication.run(GarageManagementBackendApplication.class, args);

		// WelcomeMessages messages = app.getBean(WelcomeMessages.class);

		// System.out.println(messages.sayHello());

	}

}
