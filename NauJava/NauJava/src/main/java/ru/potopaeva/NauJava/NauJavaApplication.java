package ru.potopaeva.NauJava;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class NauJavaApplication {

	public static void main(String[] args) {
		new AnnotationConfigApplicationContext(Config.class);
	}

}
