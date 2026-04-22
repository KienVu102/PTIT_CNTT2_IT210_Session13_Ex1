package com.example.session13_ex1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;

@SpringBootApplication(exclude = HibernateJpaAutoConfiguration.class)
public class Session13Ex1Application {
    public static void main(String[] args) {
        SpringApplication.run(Session13Ex1Application.class, args);
    }
}