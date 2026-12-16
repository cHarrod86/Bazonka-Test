import java.util.ArrayList;

public class Deck {
    ArrayList<Card> deck;

    public Deck() {
        deck = new ArrayList<>();
        this.fillDeck(deck);
    }



    private void fillDeck(ArrayList<Card> deck) {
            
            String[] ranks = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};

            for(String rank:ranks){
                for(int j = 0; j < 8; j++){
                    Card card = new Card(rank);
                    deck.add(card);
            }
                
        }
    }
}
