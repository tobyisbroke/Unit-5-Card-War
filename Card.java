public class Card {

    private char suit;
    private int value;

    public Card() {
        suit = 's';
        value = 1;
    }

    public Card(char suit, int value) {
        this.suit = suit;
        setValue(value);
    }

    public char getSuit() {
        return suit;
    }

    public int getValue() {
        return value;
    }

    public void setSuit(char suit) {
        this.suit = suit;
    }

    public void setValue(int value) {
        if (value < 1 || value > 13) {
            this.value = 1;
        } else {
            this.value = value;
        }
    }

    public String getSuitName() {
        switch (suit) {
            case 's':
                return "spades";
            case 'h':
                return "hearts";
            case 'd':
                return "diamonds";
            case 'c':
                return "clubs";
            default:
                return "unknown";
        }
    }

    @Override
    public String toString() {
        return value + " of " + getSuitName();
    }
}