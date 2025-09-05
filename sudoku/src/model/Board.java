package model;

public class Board {
    public static final int SIZE = 9;
    private int[][] board;
    private boolean[][] fixed;
    private boolean gameStarted;

    public Board() {
        board = new int[SIZE][SIZE];
        fixed = new boolean[SIZE][SIZE];
        gameStarted = false;
    }

    public int[][] getBoard() {
        return board;
    }

    public boolean[][] getFixed() {
        return fixed;
    }

    public boolean isGameStarted() {
        return gameStarted;
    }

    public void startGame() {
        gameStarted = true;
    }

    public boolean isValidMove(int row, int col, int num) {
        for (int i = 0; i < SIZE; i++) {
            if ((i != col && board[row][i] == num) || (i != row && board[i][col] == num))
                return false;
        }

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int i = startRow; i < startRow + 3; i++)
            for (int j = startCol; j < startCol + 3; j++)
                if ((i != row || j != col) && board[i][j] == num) return false;

        return true;
    }

    public boolean isComplete() {
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                if (board[i][j] == 0) return false;
        return true;
    }

    public boolean hasErrors() {
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                if (board[i][j] != 0 && !isValidMove(i, j, board[i][j])) return true;
        return false;
    }
}
