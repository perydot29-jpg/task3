package ru.potopaeva.NauJava;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.Scanner;

@Configuration
@ComponentScan
@EnableScheduling
@PropertySource("classpath:application.properties")
public class Config {
    @Value("${app.name}")
    private String name;
    @Value("${app.version}")
    private String version;
    @Autowired
    private CommandProcessor commandProcessor;

    @PostConstruct
    public void a(){
        System.out.println(name);
    }
    @PostConstruct
    public void commandScanner() {
//        return args ->
//        {
            try (Scanner scanner = new Scanner(System.in)) {
                System.out.println("Введите команду. 'exit' для выхода.");
                System.out.println(name+version);
                while (true) {

                    System.out.print("> ");
                    String input = scanner.nextLine();
                    if ("exit".equalsIgnoreCase(input.trim())) {
                        System.out.println("Выход из программы...");
                        break;
                    }
                    commandProcessor.processCommand(input);
                }
            }
        }

}
