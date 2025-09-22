package com.example.snakeladder.strategy.impl;

import com.example.snakeladder.strategy.StartingStrategy;
import org.springframework.stereotype.Component;

@Component
public class RollSixStartingStrategy implements StartingStrategy {
    
    @Override
    public boolean canStart(int diceRoll) {
        return diceRoll == 6;
    }
}
