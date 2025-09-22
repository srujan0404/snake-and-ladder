## UML Class Diagram

```mermaid
classDiagram
    %% Main Application
    class SnakeLadderApplication {
        <<SpringBootApplication>>
        +GameService gameService
        +main(String[] args)$ void
        +run(String... args) void
    }

    %% Entity Classes
    class Snake {
        -int start
        -int end
        +Snake(int start, int end)
        +getStart() int
        +getEnd() int
        +toString() String
    }

    class Ladder {
        -int start
        -int end
        +Ladder(int start, int end)
        +getStart() int
        +getEnd() int
        +toString() String
    }

    %% Player Model Classes
    class Player {
        <<abstract>>
        #String name
        #int position
        +Player(String name)
        +getName() String
        +getPosition() int
        +setPosition(int position) void
        +move(int steps) void
        +shouldRoll()* boolean
        +toString() String
    }

    class HumanPlayer {
        -Scanner scanner
        +HumanPlayer(String name)
        +shouldRoll() boolean
    }

    class BotPlayer {
        +BotPlayer(String name)
        +shouldRoll() boolean
    }

    %% Service Interfaces
    class DiceService {
        <<interface>>
        +roll() int
    }

    class WinningStrategy {
        <<interface>>
        +hasWon(int position, int boardSize) boolean
    }

    class StartingStrategy {
        <<interface>>
        +canStart(int diceRoll) boolean
    }

    %% Service Implementations
    class DiceServiceImpl {
        <<Service>>
        -Random random
        +DiceServiceImpl()
        +roll() int
    }

    class BoardService {
        <<Service>>
        -int BOARD_SIZE$
        -Map~Integer, Snake~ snakes
        -Map~Integer, Ladder~ ladders
        +BoardService()
        -initializeBoard() void
        +getBoardSize() int
        +movePlayer(Player player, int diceRoll) int
        +displayBoard() void
    }

    class GameService {
        <<Service>>
        +DiceService diceService
        +BoardService boardService
        +WinningStrategy winningStrategy
        +StartingStrategy startingStrategy
        -List~Player~ players
        -int currentPlayerIndex
        +initializeGame() void
        +playGame() void
    }

    %% Strategy Implementations
    class ExactWinningStrategy {
        <<Component>>
        +hasWon(int position, int boardSize) boolean
    }

    class RollSixStartingStrategy {
        <<Component>>
        +canStart(int diceRoll) boolean
    }

    %% Inheritance Relationships
    Player <|-- HumanPlayer : extends
    Player <|-- BotPlayer : extends
    DiceService <|.. DiceServiceImpl : implements
    WinningStrategy <|.. ExactWinningStrategy : implements
    StartingStrategy <|.. RollSixStartingStrategy : implements

```
