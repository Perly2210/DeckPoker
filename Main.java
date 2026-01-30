public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();

        deck.shuffle(); // Mezcla el deck
        deck.head();    // Muestra y quita la primera carta
        deck.pick();    // Muestra y quita una carta al azar
        deck.hand();    // Reparte 5 cartas
    }
}