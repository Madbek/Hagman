public class HangmanGame {
    private String mysteryWord;
    private char[] guessedWord;
    private final int hp;
    private String usedSymbols = "";

    public HangmanGame(int hp){
        this.hp = hp;
    }
    public void checkLetter(String s){
        s = s.toLowerCase();
        char letter = s.charAt(0);

        if (!usedSymbols.contains(s)){
            if (mysteryWord.contains(s)){
                for (int i = 0; i < mysteryWord.length(); i++){
                    if (mysteryWord.charAt(i) == letter){
                        guessedWord[i] = letter;
                    }
                }
            }
        }
    }
}
