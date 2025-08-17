package com.kyunc.service;

import jakarta.ejb.Stateless;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Stateless
public class HelloServiceImpl implements HelloService {

    @Override
    public String sayHello(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, Anonymous!";
        }

        return switch (name.toLowerCase()) {
            case "java", "jakarta" -> "Hello, %s! Welcome to Jakarta EE!".formatted(name);
            case "payara" -> "Hello, %s! Thanks for the great server!".formatted(name);
            default -> "Hello, %s!".formatted(name);
        };
    }

    @Override
    public String getCurrentTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "現在時刻: %s".formatted(now.format(formatter));
    }
}
