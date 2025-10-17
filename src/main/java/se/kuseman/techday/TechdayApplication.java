package se.kuseman.techday;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackageClasses = TechdayApplication.class)
public class TechdayApplication {

	public static void main(String[] args) {
		SpringApplication.run(TechdayApplication.class, args);
	}

}
