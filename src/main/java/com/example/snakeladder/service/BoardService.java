package com.example.snakeladder.service;

import com.example.snakeladder.entity.Ladder;
import com.example.snakeladder.entity.Snake;
import com.example.snakeladder.model.Player;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class BoardService {
    private static final int BOARD_SIZE = 100;
    private final Map<Integer, Snake> snakes;
    private final Map<Integer, Ladder> ladders;

    public BoardService() {
        this.snakes = new HashMap<>();
        this.ladders = new HashMap<>();
        initializeBoard();
    }

    private void initializeBoard() {
        snakes.put(17, new Snake(17, 7));
        snakes.put(62, new Snake(62, 19));
        snakes.put(87, new Snake(87, 24));
        snakes.put(93, new Snake(93, 73));
        snakes.put(95, new Snake(95, 75));

        ladders.put(4, new Ladder(4, 14));
        ladders.put(9, new Ladder(9, 31));
        ladders.put(21, new Ladder(21, 42));
        ladders.put(28, new Ladder(28, 84));
        ladders.put(51, new Ladder(51, 67));
    }

    public int getBoardSize() {
        return BOARD_SIZE;
    }

    public int movePlayer(Player player, int diceRoll) {
        int newPosition = player.getPosition() + diceRoll;
        
        if (newPosition > BOARD_SIZE) {
            return player.getPosition(); 
        }

        if (snakes.containsKey(newPosition)) {
            Snake snake = snakes.get(newPosition);
            System.out.println("Snake bit player");
            newPosition = snake.getEnd();
        }
        else if (ladders.containsKey(newPosition)) {
            Ladder ladder = ladders.get(newPosition);
            System.out.println("ladder");
            newPosition = ladder.getEnd();
        }

        player.setPosition(newPosition);
        return newPosition;
    }

    public void displayBoard() {
        System.out.println("Snakes:");
        for (Snake snake : snakes.values()) {
            System.out.println(snake);
        }
        System.out.println("Ladders:");
        for (Ladder ladder : ladders.values()) {
            System.out.println(ladder);
        }
    }
}
