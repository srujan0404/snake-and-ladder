package com.example.snakeladder.model;

import java.util.Scanner;

public class HumanPlayer extends Player {
    private final Scanner scanner;

    public HumanPlayer(String name) {
        super(name);
        this.scanner = new Scanner(System.in);
    }

    @Override
    public boolean shouldRoll() {
        System.out.print(name + ", press Enter to roll the dice...");
        scanner.nextLine();
        return true;
    }
}
