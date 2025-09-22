package com.example.snakeladder.service;

import com.example.snakeladder.model.BotPlayer;
import com.example.snakeladder.model.HumanPlayer;
import com.example.snakeladder.model.Player;
import com.example.snakeladder.strategy.StartingStrategy;
import com.example.snakeladder.strategy.WinningStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GameService {
    
    @Autowired
    private DiceService diceService;
    
    @Autowired
    private BoardService boardService;
    
    @Autowired
    private WinningStrategy winningStrategy;
    
    @Autowired
    private StartingStrategy startingStrategy;
    
    private List<Player> players;
    private int currentPlayerIndex;

    public void initializeGame() {
        players = new ArrayList<>();
        players.add(new HumanPlayer("Human"));
        players.add(new BotPlayer("Bot"));
        currentPlayerIndex = 0;
        
        System.out.println("🎮 Welcome to Snake and Ladder Game! 🎮");
        System.out.println("Players: " + players.get(0).getName() + " vs " + players.get(1).getName());
        System.out.println("Rules:");
        System.out.println("- Roll 6 to start the game");
        System.out.println("- Land exactly on 100 to win");
        System.out.println("- Avoid snakes and use ladders wisely!");
        
        boardService.displayBoard();
    }

    public void playGame() {
        initializeGame();
        
        while (true) {
            Player currentPlayer = players.get(currentPlayerIndex);
            
            if (currentPlayer.shouldRoll()) {
                int diceRoll = diceService.roll();
                System.out.println("player rolled: " + diceRoll);
                
                if (currentPlayer.getPosition() == 0) {
                    if (startingStrategy.canStart(diceRoll)) {
                        System.out.println("player can start the game!");
                        boardService.movePlayer(currentPlayer, diceRoll);
                    } else {
                        System.out.println("player needs to roll a 6 to start!");
                    }
                } else {
                    boardService.movePlayer(currentPlayer, diceRoll);
                }
                
                System.out.println(currentPlayer);
                
                if (winningStrategy.hasWon(currentPlayer.getPosition(), boardService.getBoardSize())) {
                    System.out.println("player won");
                    break;
                }
                
                System.out.println("----");
            }
            
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        }
        
        System.out.println("Thanks for playing!");
    }
}
