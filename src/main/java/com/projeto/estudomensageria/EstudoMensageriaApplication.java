package com.projeto.estudomensageria;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableRabbit
@SpringBootApplication
public class EstudoMensageriaApplication {

    public static void main(String[] args) {
        SpringApplication.run(EstudoMensageriaApplication.class, args);
    }
}
