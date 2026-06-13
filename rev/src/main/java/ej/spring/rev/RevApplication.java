package ej.spring.rev;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;


@EnableCaching
@SpringBootApplication
public class RevApplication {

	public static void main(String[] args) {
		SpringApplication.run(RevApplication.class, args);
	}

}
