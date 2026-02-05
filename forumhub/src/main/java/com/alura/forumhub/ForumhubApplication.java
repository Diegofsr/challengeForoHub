package com.alura.forumhub;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class ForumhubApplication {

    public static void main(String[] args) {
        SpringApplication.run(ForumhubApplication.class, args);
    }

    // Agrega este Bean temporalmente para generar tu clave
    @Bean
    public CommandLineRunner generarClave(PasswordEncoder passwordEncoder) {
        return args -> {
            System.out.println("----------------------------------------");
            System.out.println("TU CLAVE ENCRIPTADA PARA '123456' ES:");
            System.out.println(passwordEncoder.encode("123456"));
            System.out.println("----------------------------------------");
        };
    }
}