import java.util.*;

class Snake {
    private int head;
    private int tail;

    public Snake(int head, int tail) {
        this.head = head;
        this.tail = tail;
    }

    public int getHead() { return head; }
    public int getTail() { return tail; }
}

class Ladder {
    private int start;
    private int end;

    public Ladder(int start, int end) {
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
                System.out.println("🐍 Oops! Bitten by snake at " + position);
                return s.getTail();
            }
        }
        return position;
    }

    public int checkForLadder(int position) {
        for (Ladder l : ladders) {
            if (l.getStart() == position) {
                System.out.println("🪜 You climbed a ladder from " + position + " to " + l.getEnd());
                return l.getEnd();
            }
        }
        return position;
    }
}

class Game {
    private Player player;
    private Board board;
    private Random rand;

    public Game(Player player, Board board) {
        this.player = player;
        this.board = board;
        this.rand = new Random();
    }

    private int rollDice() {
        return rand.nextInt(6) + 1;
    }

    public void start() {
        System.out.println("\n🎮 *Snake & Ladder Game Started!*");
        System.out.println("------------------------------------");

        while (player.getPosition() < board.getFinalPos()) {

            int dice = rollDice();
            System.out.println(player.getName() + " rolled: " + dice);

            int newPosition = player.getPosition() + dice;

            if (newPosition > board.getFinalPos())
                newPosition = board.getFinalPos();

            // Check ladder or snake
            newPosition = board.checkForLadder(newPosition);
            newPosition = board.checkForSnake(newPosition);

            player.setPosition(newPosition);

            System.out.println("📍 " + player.getName() + " is now at: " + player.getPosition());
            System.out.println("------------------------------------");
        }

        System.out.println("🎉 Congratulations " + player.getName() + "! You reached 100!");
    }
}

public class SnakeAndLadderOOP {
    public static void main(String[] args) {

        // Create board
        Board board = new Board();

        // Add snakes
        board.addSnake(new Snake(25, 5));
        board.addSnake(new Snake(75, 45));

        // Add ladders
        board.addLadder(new Ladder(10, 30));
        board.addLadder(new Ladder(40, 90));

        // Create player
        Player player = new Player("Player 1");

        // Start game
        Game game = new Game(player, board);
        game.start();
    }
}
