package com.example.snakeladder.strategy.impl;

import com.example.snakeladder.strategy.WinningStrategy;
import org.springframework.stereotype.Component;

@Component
public class ExactWinningStrategy implements WinningStrategy {
    
    @Override
    public boolean hasWon(int position, int boardSize) {
        return position == boardSize;
    }
}
