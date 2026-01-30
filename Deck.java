import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Deck {

    private ArrayList<Card> cards;
    private ArrayList<Card> removedCards;

    public Deck() {
        cards = new ArrayList<>();
        removedCards = new ArrayList<>();

        String[] palos = {"Tréboles", "Corazones", "Picas", "Diamantes"};
        String[] valores = {"2","3","4","5","6","7","8","9","10","A","J","Q","K"};

        for (String palo : palos) {
            String color = (palo.equals("Corazones") || palo.equals("Diamantes")) ? "Rojo" : "Negro";

            for (String valor : valores) {
                cards.add(new Card(palo, color, valor));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
        System.out.println("Se mezcló el Deck.");
    }

    public void head() {
        if (cards.isEmpty()) {
            System.out.println("No quedan cartas en el deck.");
            return;
        }
        Card c = cards.remove(0);
        removedCards.add(c);
        System.out.println(c);
        System.out.println("Quedan " + cards.size());
    }

    public void pick() {
        if (cards.isEmpty()) {
            System.out.println("No quedan cartas en el deck.");
            return;
        }
        Random random = new Random();
        int index = random.nextInt(cards.size());
        Card c = cards.remove(index);
        removedCards.add(c);
        System.out.println(c);
        System.out.println("Quedan " + cards.size());
    }

    public Card[] hand() {
        if (cards.size() < 5) {
            System.out.println("No hay suficientes cartas para repartir una mano.");
            return null;
        }

        Card[] mano = new Card[5];

        for (int i = 0; i < 5; i++) {
            mano[i] = cards.remove(0);
            removedCards.add(mano[i]);
            System.out.println(mano[i]);
        }

        System.out.println("Quedan " + cards.size());
        return mano;
    }
}