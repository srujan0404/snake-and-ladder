package com.example.snakeladder.strategy;

public interface WinningStrategy {
    boolean hasWon(int position, int boardSize);
}
