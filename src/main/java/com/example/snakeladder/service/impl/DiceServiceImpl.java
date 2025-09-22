package com.example.snakeladder.service.impl;

import com.example.snakeladder.service.DiceService;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class DiceServiceImpl implements DiceService {
    private final Random random;

    public DiceServiceImpl() {
        this.random = new Random();
    }

    @Override
    public int roll() {
        return random.nextInt(6) + 1;
    }
}
