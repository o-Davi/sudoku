package service;

import model.Board;

public class GameService {
    private Board board;

    public GameService(Board board) {
        this.board = board;
    }

    public void placeNumber(int row, int col, int num) {
        if (board.getFixed()[row][col] || board.getBoard()[row][col] != 0) {
            System.out.println("Não é possível colocar o número nesta posição.");
            return;
        }
        board.getBoard()[row][col] = num;
        System.out.println("Número adicionado!");
    }

    public void removeNumber(int row, int col) {
        if (board.getFixed()[row][col]) {
            System.out.println("Este número é fixo e não pode ser removido.");
            return;
        }
        board.getBoard()[row][col] = 0;
        System.out.println("Número removido!");
    }

    public void clearUserNumbers() {
        for (int i = 0; i < Board.SIZE; i++)
            for (int j = 0; j < Board.SIZE; j++)
                if (!board.getFixed()[i][j]) board.getBoard()[i][j] = 0;
        System.out.println("Números do jogador removidos.");
    }

    public boolean finalizeGame() {
        if (!board.isComplete()) {
            System.out.println("O jogo não está completo. Preencha todos os espaços.");
            return false;
        }
        if (board.hasErrors()) {
            System.out.println("O jogo está completo, mas contém erros.");
            return false;
        }
        System.out.println("Parabéns! Sudoku completo e correto. Finalizando o jogo.");
        return true;
    }

    public Board getBoard() {
        return board;
    }
}
