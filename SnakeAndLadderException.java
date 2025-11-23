import java.util.*;

// ---------------- CUSTOM EXCEPTIONS ----------------

class InvalidBoardPositionException extends Exception {
    public InvalidBoardPositionException(String message) {
        super(message);
    }
}

class InvalidDiceValueException extends Exception {
    public InvalidDiceValueException(String message) {
        super(message);
    }
}


// ---------------- ENTITY CLASSES ----------------

class Snake {
    private int head;
    private int tail;

    public Snake(int head, int tail) throws InvalidBoardPositionException {
        if (head <= tail)
            throw new InvalidBoardPositionException("Snake head must be greater than tail!");
        this.head = head;
        this.tail = tail;
    }

    public int getHead() { return head; }
    public int getTail() { return tail; }
}

class Ladder {
    private int start;
    private int end;

    public Ladder(int start, int end) throws InvalidBoardPositionException {
        if (start >= end)
            throw new InvalidBoardPositionException("Ladder start must be less than end!");
        this.start = start;
        this.end = end;
    }

    public int getStart() { return start; }
    public int getEnd() { return end; }
}

class Player {
    private String name;
    private int position;

    public Player(String name) {
        this.name = name;
        this.position = 0;
    }

    public String getName() { return name; }
    public int getPosition() { return position; }
    public void setPosition(int pos) { this.position = pos; }
}


// ---------------- BOARD CLASS ----------------

class Board {
    private int finalPos = 100;
    private List<Snake> snakes;
    private List<Ladder> ladders;

    public Board() {
        snakes = new ArrayList<>();
        ladders = new ArrayList<>();
    }

    public int getFinalPos() { return finalPos; }

    public void addSnake(Snake s) {
        snakes.add(s);
    }

    public void addLadder(Ladder l) {
        ladders.add(l);
    }

    public int checkForSnake(int position) {
        for (Snake s : snakes) {
            if (s.getHead() == position) {
                System.out.println("🐍 Snake bite at " + position);
                return s.getTail();
            }
        }
        return position;
    }

    public int checkForLadder(int position) {
        for (Ladder l : ladders) {
            if (l.getStart() == position) {
                System.out.println("🪜 Ladder climbed from " + position + " to " + l.getEnd());
                return l.getEnd();
            }
        }
        return position;
    }
}


// ---------------- GAME CLASS ----------------

class Game {
    private Player player;
    private Board board;
    private Random rand;

    public Game(Player player, Board board) {
        this.player = player;
        this.board = board;
        this.rand = new Random();
    }

    private int rollDice() throws InvalidDiceValueException {
        int dice = rand.nextInt(6) + 1;

        if (dice < 1 || dice > 6)
            throw new InvalidDiceValueException("Dice value out of range!");

        return dice;
    }

    public void start() {
        System.out.println("\n🎮 *Game Started*");
        System.out.println("--------------------------------");

        while (player.getPosition() < board.getFinalPos()) {
            try {
                int dice = rollDice();
                System.out.println(player.getName() + " rolled: " + dice);

                int newPosition = player.getPosition() + dice;

                // Ensure position stays within valid board limits
                if (newPosition > board.getFinalPos())
                    throw new InvalidBoardPositionException("Position exceeded board limit!");

                // Check snakes/ladders
                newPosition = board.checkForLadder(newPosition);
                newPosition = board.checkForSnake(newPosition);

                player.setPosition(newPosition);

                System.out.println("📍 Position: " + player.getPosition());
                System.out.println("--------------------------------");

            } catch (InvalidDiceValueException e) {
                System.out.println("❌ Dice Error: " + e.getMessage());
            } catch (InvalidBoardPositionException e) {
                System.out.println("⚠ Adjusting position: " + e.getMessage());
                player.setPosition(board.getFinalPos()); // force to 100
            } catch (Exception e) {
                System.out.println("Unexpected Error: " + e.getMessage());
            }
        }

        System.out.println("🎉 Congratulations " + player.getName() + ", you won!");
    }
}


// ---------------- DRIVER CLASS ----------------

public class SnakeAndLadderException {
    public static void main(String[] args) {
        try {
            Board board = new Board();

            // add snakes
            board.addSnake(new Snake(25, 5));
            board.addSnake(new Snake(75, 45));

            // add ladders
            board.addLadder(new Ladder(10, 30));
            board.addLadder(new Ladder(40, 90));

            Player player = new Player("Player 1");

            Game game = new Game(player, board);
            game.start();

        } catch (InvalidBoardPositionException e) {
            System.out.println("Board Setup Error: " + e.getMessage());
        }
    }
}
