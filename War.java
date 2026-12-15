import java.util.Random;

public class War {

    private static final char[] SUITS = {'s', 'h', 'd', 'c'};

    public static void main(String[] args) {
        Random generator = new Random();

        Card computer = new Card();
        Card player = new Card();

        computer.setSuit(SUITS[generator.nextInt(SUITS.length)]);
        computer.setValue(generator.nextInt(13) + 1);

        player.setSuit(SUITS[generator.nextInt(SUITS.length)]);
        player.setValue(generator.nextInt(13) + 1);

        while (player.getValue() == computer.getValue()
                && player.getSuit() == computer.getSuit()) {
            player.setSuit(SUITS[generator.nextInt(SUITS.length)]);
        }

        System.out.println("Computer's card: " + computer);
        System.out.println("Player's card: " + player);

        if (computer.getValue() == player.getValue()) {
            System.out.println("The cards are equal");
        } else if (computer.getValue() > player.getValue()) {
            System.out.println("The computer wins");
        } else {
            System.out.println("The player wins");
        }
    }
}