package com.example.snakeladder;

import com.example.snakeladder.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class
 * Implements CommandLineRunner to start the game automatically
 */
@SpringBootApplication
public class SnakeLadderApplication implements CommandLineRunner {

    @Autowired
    private GameService gameService;

    public static void main(String[] args) {
        SpringApplication.run(SnakeLadderApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        gameService.playGame();
    }
}
