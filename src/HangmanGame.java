public class HangmanGame {
    private String mysteryWord;
    private char[] guesseWord;
    private final int hp;
    private String usedSymbols;

    public HangmanGame(int hp){
        this.hp = hp;
    }

    public void start(){
        String[] words = {"морковь", "кот", "собака", "снеговик", "санта"};
    }
}
