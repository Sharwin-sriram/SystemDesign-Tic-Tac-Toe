
public class Board {

    private Symbol[][] board;
    private int size;

    public Board(int size) {
        this.size = size;
        board = new Symbol[size][size];
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = Symbol.EMPTY;
            }
        }
    }

    boolean makeMove(int row, int col, Symbol symbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        board[row][col] = symbol;
        return true;
    }

    private boolean isValidMove(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            return false;
        }
        return board[row][col] == Symbol.EMPTY;
    }

    public Symbol getCell(int i, int j) {
        return board[i][j];
    }

    public boolean isBoardFull() {
        for(int i = 0 ; i < size ; i++) {
            for(int j = 0 ; j < size ; j++) {
                if(board[i][j] == Symbol.EMPTY) return false;
            }
        }
        return true;
    }

    public void displayBoard() {
        System.out.println();
        System.out.println("Current Board");
        System.out.println();
        for (int i = 0; i < size; i++) {
            System.out.println(" ");
            for (int j = 0; j < size; j++) {
                if (board[i][j] == Symbol.EMPTY) {
                    System.out.print(" ");
                } else {
                    System.out.print(board[i][j]);
                }
                if (j < size - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
            if (i < size - 1) {
                System.out.print("----------");
            }
        }
    }

    public int getSize() {
        return size;
    }

}
