

public class Card {
    private int value;
    private String rank;

    public Card(String rank) {
        this.rank = rank;

        switch (rank) {
            case "Ace" -> value = 15;
            case "Two" -> value = 2;
            case "Three" -> value = 3;
            case "Four" -> value = 4;
            case "Five" -> value = 5;
            case "Six" -> value = 6;
            case "Seven" -> value = 7;
            case "Eight" -> value = 8;
            case "Nine" -> value = 9;
            case "Ten", "Jack", "Queen", "King" -> value = 10;
            default -> throw new AssertionError();
        }
    }

    public int getValue() {
        return value;
    }

    public String getRank() {
        return rank;
    }

    @Override
    public String toString() {
        return rank + " of " + value;
    }
}