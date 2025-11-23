import java.util.Random;

public class SnakeAndLadderSimple {
    public static void main(String[] args) {

        Random rand = new Random();
        int position = 0;   // player starts at 0
        int finalPos = 100; // game ends at 100

        // Simple snakes and ladders
        int snake1 = 25, snake1Tail = 5;
        int snake2 = 75, snake2Tail = 45;

        int ladder1 = 10, ladder1Top = 30;
        int ladder2 = 40, ladder2Top = 90;

        while (position < finalPos) {

            // rolling dice using random and arithmetic operators
            int dice = rand.nextInt(6) + 1;
            System.out.println("Dice rolled: " + dice);

            // move forward using +
            position = position + dice;

            // check if beyond final position using >
            if (position > finalPos) {
                position = finalPos; // set to 100
            }

            // check for ladders using == and ||
            if (position == ladder1 || position == ladder2) {
                if (position == ladder1) position = ladder1Top;
                if (position == ladder2) position = ladder2Top;
                System.out.println("You climbed a ladder!");
            }

            // check for snakes using ==
            if (position == snake1) {
                position = snake1Tail;
                System.out.println("Oops! Bitten by Snake!");
            }
            if (position == snake2) {
                position = snake2Tail;
                System.out.println("Oops! Bitten by Snake!");
            }

            // display position
            System.out.println("Current position: " + position);
            System.out.println("------------------------------");
        }

        System.out.println("🎉 Congratulations! You reached 100!");
    }
}
