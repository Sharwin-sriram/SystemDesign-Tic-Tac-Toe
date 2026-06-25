public class Main {
    public static void main(String[] args) {
        Player p1 = new Player("Sharwin", Symbol.X);
        Player p2 = new Player("Bot", Symbol.O);

        Game game = new Game(p1,p2);
        game.startGame();
    }
}
