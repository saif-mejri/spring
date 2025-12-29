package com.example.bi1test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling //hedhi besh we activate it
public class Bi1testApplication {

    public static void main(String[] args) {
        SpringApplication.run(Bi1testApplication.class, args);
    }

}

