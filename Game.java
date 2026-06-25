
import java.util.Scanner;

public class Game {

    private Player[] players;
    private Board board;
    private int currentPlayerIndex;

    public Game(Player p1, Player p2) {
        this.board = new Board(3);
        this.players = new Player[]{p1, p2};
        this.currentPlayerIndex = 0;
    }

    void startGame() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Tic Tac Toe Game");
        System.out.println("Enter a row and column b/w 0 and 2");
        board.displayBoard();

        while (true) {
            Player currentPlayer = players[currentPlayerIndex];
            System.out.println(currentPlayer.getPlayerName() + "'s Turn");
            System.out.println("Symbol: " + currentPlayer.getSymbol());
            System.out.print("Enter row: ");
            int row = sc.nextInt();
            System.out.print("Enter column: ");
            int col = sc.nextInt();
            boolean moveSuccess = board.makeMove(row, col, currentPlayer.getSymbol());
            board.displayBoard();
            if (!moveSuccess) {
                System.out.println("Invlid move");
                board.displayBoard();
                continue;
            }
            if (isWinner(currentPlayer.getSymbol())) {
                System.out.println(currentPlayer.getPlayerName() + " Wins the game");
                board.displayBoard();
                break;
            }
            if (board.isBoardFull()) {
                System.out.println("Game Draw");
                board.displayBoard();
                break;
            }
            switchPlayer();
        }
    }

    private boolean isWinner(Symbol symbol) {
        return checkRows(symbol) || checkColumns(symbol) || checkDiagnol(symbol) || checkAntiDiagonal(symbol);
    }

    private boolean checkColumns(Symbol symbol) {
        int size = board.getSize();
        for (int j = 0; j < size; j++) {
            for (int i = 0; i < size; i++) {
                if (board.getCell(j, i) != symbol) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean checkRows(Symbol symbol) {
        int size = board.getSize();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board.getCell(i, i) != symbol) {
                    return false;
                }

            }
        }

        return true;
    }

    private boolean checkDiagnol(Symbol symbol) {
        int size = board.getSize();
        for (int i = 0; i < size; i++) {
            if (board.getCell(i, i) != symbol) {
                return false;
            }
        }
        return true;
    }

    private boolean checkAntiDiagonal(Symbol symbol) {
        int size = board.getSize();

        for (int i = 0; i < size; i++) {
            if (board.getCell(i, size - 1 - i) != symbol) {
                return false;
            }
        }

        return true;
    }

    private void switchPlayer() {
        currentPlayerIndex = 1 - currentPlayerIndex;
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }
}
