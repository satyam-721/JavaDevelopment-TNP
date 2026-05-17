package com.satyam.SpringBootLearn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
/*Anotation inside this : 1) @ComponentScan
                            2) @AutoConfiguration
                            3) @ SpringBootConfiguaration       */
public class SpringBootLearnApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootLearnApplication.class, args);
	}

}
